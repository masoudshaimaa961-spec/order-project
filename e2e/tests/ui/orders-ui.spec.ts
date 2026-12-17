import { test, expect } from '@playwright/test';

const STUDENT_ID = '202310650';

test('valid order form submission shows PAID confirmation', async ({ page }) => {
  await page.goto('/');

  await page.getByLabel(/customer/i).fill('C-' + STUDENT_ID);
  await page.getByLabel(/quantity/i).fill('2');
  await page.getByLabel(/price/i).fill('50');
  await page.getByRole('button', { name: /submit|create|order|place/i }).click();

  await expect(page.getByText(/PAID/i)).toBeVisible();
});

test('invalid quantity shows error message', async ({ page }) => {
  await page.goto('/');

  await page.getByLabel(/customer/i).fill('C-' + STUDENT_ID);
  await page.getByLabel(/quantity/i).fill('0');
  await page.getByLabel(/price/i).fill('50');
  await page.getByRole('button', { name: /submit|create|order|place/i }).click();

  await expect(page.getByText(/invalid|error|quantity|must be/i)).toBeVisible();
});