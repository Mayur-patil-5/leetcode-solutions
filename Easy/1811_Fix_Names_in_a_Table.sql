-- Problem: Fix Names in a Table
-- Problem ID: 1811
-- Difficulty: Easy
-- Language: MySQL
-- Runtime: 1304 ms
-- Memory: 0B
-- Synced From: LeetCode
-- Date: 2026-12-11

# Write your MySQL query statement below
SELECT 
 user_id,
CONCAT(
    UPPER(LEFT(name, 1)), 
    LOWER(SUBSTRING(name, 2))
) AS name
FROM Users
ORDER BY user_id;

