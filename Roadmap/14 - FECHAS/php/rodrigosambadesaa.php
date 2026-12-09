<?php
declare(strict_types=1);
$current = new DateTimeImmutable();
$birth = new DateTimeImmutable('1994-10-14 12:00:00');
$years = (int) $birth->diff($current)->y;
echo "Years elapsed: {$years}", PHP_EOL;
foreach (['d/m/Y','Y-m-d','H:i:s','F','l','D, d M Y','Y/m/d H:i:s','d o F o Y','D, F d, Y','z'] as $format) echo $birth->format($format), PHP_EOL;