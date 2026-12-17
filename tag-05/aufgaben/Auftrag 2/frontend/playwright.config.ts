import { resolve } from 'node:path';
import { defineConfig } from '@playwright/test';

const frontendUrl = 'http://127.0.0.1:4202';
const backendFolder = resolve(__dirname, '../../Auftrag 1/Lehrerprojekt/spring-boot-angular-basic-lw2');
const reuseExistingServer = !process.env.CI;

export default defineConfig({
  testDir: './e2e',
  reporter: [['list'], ['html', { open: 'never' }]],
  use: {
    browserName: 'chromium',
    baseURL: frontendUrl,
    screenshot: 'only-on-failure',
    trace: 'retain-on-failure',
  },
  webServer: [
    {
      command: process.platform === 'win32'
        ? 'mvnw.cmd -q spring-boot:run'
        : 'sh ./mvnw -q spring-boot:run',
      cwd: backendFolder,
      env: { SERVER_ADDRESS: '127.0.0.1', SERVER_PORT: '8082' },
      url: 'http://127.0.0.1:8082/students',
      reuseExistingServer,
      timeout: 180_000,
    },
    {
      command: 'npm run start',
      url: `${frontendUrl}/`,
      reuseExistingServer,
      timeout: 120_000,
    },
  ],
});
