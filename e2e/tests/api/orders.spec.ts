import { test, expect } from '@playwright/test';

test('create order (201) and fetch it by id (200)', async ({ request }) => {
  const createRes = await request.post('/api/orders', {
    data: {
      customerId: 'C-100',
      quantity: 2,
      unitPrice: 50,
    },
  });

  expect(createRes.status()).toBe(201);
  const created = await createRes.json();
  expect(created.id).toBeTruthy();
  expect(created.status).toBe('PAID');

  const getRes = await request.get(`/api/orders/${created.id}`);
  expect(getRes.status()).toBe(200);
  const fetched = await getRes.json();
  expect(fetched.id).toBe(created.id);
});

test('invalid order request returns 400 and missing id returns 404', async ({ request }) => {
  const badRes = await request.post('/api/orders', {
    data: {
      customerId: '',
      quantity: 0,
      unitPrice: 10,
    },
  });
  expect(badRes.status()).toBe(400);

  const notFoundRes = await request.get('/api/orders/non-existent-id-999');
  expect(notFoundRes.status()).toBe(404);
});