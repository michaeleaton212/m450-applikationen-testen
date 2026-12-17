import { randomUUID } from 'node:crypto';
import { expect, test } from '@playwright/test';

test('Name und E-Mail eingeben', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('link', { name: 'Add Students' }).click();

  const name = page.getByLabel('Name', { exact: true });
  const email = page.getByLabel('Email', { exact: true });
  await name.fill('Mila Muster');
  await email.fill('mila@example.test');

  await expect(name).toHaveValue('Mila Muster');
  await expect(email).toHaveValue('mila@example.test');
});

test('Schüler speichern und in der Liste wiederfinden', async ({ page }) => {
  const email = `mila-${randomUUID()}@example.test`;
  await page.goto('/addstudents');
  await page.getByLabel('Name', { exact: true }).fill('Mila Muster');
  await page.getByLabel('Email', { exact: true }).fill(email);
  await page.getByRole('button', { name: 'Submit' }).click();

  await expect(page).toHaveURL(/\/students$/);
  const row = page.getByRole('row').filter({ hasText: email });
  await expect(row.getByRole('cell', { name: 'Mila Muster', exact: true })).toBeVisible();
  await expect(row.getByRole('link', { name: email, exact: true })).toBeVisible();
});

test('Leere E-Mail verhindert das Speichern', async ({ page }) => {
  const name = `Ungültig ${randomUUID()}`;
  await page.goto('/addstudents');
  await page.getByLabel('Name', { exact: true }).fill(name);

  await expect(page.getByLabel('Email', { exact: true })).toHaveValue('');
  await expect(page.getByText('Email is required', { exact: true })).toBeVisible();
  await expect(page.getByRole('button', { name: 'Submit' })).toBeDisabled();

  await page.getByRole('link', { name: 'List Students' }).click();
  await expect(page.getByRole('cell', { name: 'Jonas', exact: true })).toBeVisible();
  await expect(page.getByRole('cell', { name, exact: true })).toHaveCount(0);
});

test('List Students zeigt die Tabelle mit E-Mail-Link', async ({ page }) => {
  await page.goto('/');
  await page.getByRole('link', { name: 'List Students' }).click();

  const table = page.getByRole('table');
  await expect(table.getByRole('columnheader', { name: 'Name' })).toHaveText('Name');
  await expect(table.getByRole('columnheader', { name: 'Email' })).toHaveText('Email');
  const emailLink = table.getByRole('link', { name: 'jonas@tbz.ch', exact: true });
  await expect(emailLink).toBeVisible();
  await expect(emailLink).toHaveAttribute('href', 'mailto:jonas@tbz.ch');
});
