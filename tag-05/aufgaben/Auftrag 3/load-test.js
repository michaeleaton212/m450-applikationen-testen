import http from 'k6/http';
import { check, sleep } from 'k6';

const vus = Number(__ENV.LOAD_VUS || 1);
const url = 'http://127.0.0.1:8083/students';

export const options = {
  vus,
  duration: '6s',
  thresholds: {
    http_req_failed: ['rate==0'],
    checks: ['rate==1'],
  },
};

export default function () {
  const response = http.get(url, { timeout: '3s' });
  check(response, {
    'HTTP 200': result => result.status === 200,
    'JSON-Liste': result => {
      if (result.status !== 200) return false;
      try {
        return Array.isArray(result.json());
      } catch {
        return false;
      }
    },
  });
  sleep(0.1);
}

export function handleSummary({ metrics }) {
  const duration = metrics.http_req_duration.values;
  const requests = metrics.http_reqs.values.count;
  const errors = metrics.http_req_failed.values.rate * 100;
  const checks = metrics.checks.values.rate * 100;
  return {
    stdout: `${vus} VU | ${requests} Requests | Ø ${duration.avg.toFixed(2)} ms | ` +
      `p95 ${duration['p(95)'].toFixed(2)} ms | Fehler ${errors.toFixed(2)} % | ` +
      `Checks ${checks.toFixed(2)} %\n`,
  };
}
