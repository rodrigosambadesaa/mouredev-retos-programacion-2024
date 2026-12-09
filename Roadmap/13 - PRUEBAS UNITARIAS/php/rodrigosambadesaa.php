<?php

declare(strict_types=1);

function sum(int $left, int $right): int
{
    return $left + $right;
}

function assert_true(bool $condition, string $message): void
{
    if (!$condition) {
        throw new RuntimeException($message);
    }
}

function test_sum(): void
{
    assert_true(sum(2, 3) === 5, '2 + 3 must equal 5');
    assert_true(sum(-10, 4) === -6, '-10 + 4 must equal -6');
    assert_true(sum(0, 0) === 0, '0 + 0 must equal 0');
}

function test_profile(): void
{
    $profile = [
        'name' => 'Rodrigo',
        'age' => 32,
        'birth_date' => '1994-10-14',
        'programming_languages' => ['PHP', 'C', 'Java'],
    ];
    foreach (['name', 'age', 'birth_date', 'programming_languages'] as $field) {
        assert_true(array_key_exists($field, $profile), "Missing field: {$field}");
    }
    assert_true($profile['name'] === 'Rodrigo', 'Unexpected name');
    assert_true($profile['age'] === 32, 'Unexpected age');
    assert_true($profile['birth_date'] === '1994-10-14', 'Unexpected birth date');
    assert_true(count($profile['programming_languages']) === 3, 'Unexpected languages');
}

test_sum();
test_profile();
echo "All tests passed\n";