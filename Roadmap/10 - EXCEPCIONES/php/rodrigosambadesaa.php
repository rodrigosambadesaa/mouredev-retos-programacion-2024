<?php
// Reto #10: exception handling for invalid division.









try { throw new RuntimeException('error controlado'); } catch (RuntimeException $e) { echo $e->getMessage().PHP_EOL; }