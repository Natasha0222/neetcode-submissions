-- Write your query below
SELECT customer_id, customer_name
FROM customers c
WHERE EXISTS (
    SELECT 1
    FROM orders o
    WHERE o.customer_id = c.customer_id
      AND o.product_name = 'A'
)
AND EXISTS(
    SELECT 1
    FROM orders o
    WHERE o.customer_id=c.customer_id
    AND o.product_name='B'
)
AND NOT EXISTS (
    SELECT 1
    FROM orders o
    WHERE o.customer_id = c.customer_id
      AND o.product_name = 'C'
)
ORDER BY customer_name