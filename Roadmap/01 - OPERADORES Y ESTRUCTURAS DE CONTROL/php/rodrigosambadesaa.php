<?php
for ($i = 1; $i <= 55; $i++) {
    if ($i >= 10 && $i % 2 === 0 && $i !== 16 && $i % 3 !== 0) {
        echo $i . PHP_EOL;
    }
}