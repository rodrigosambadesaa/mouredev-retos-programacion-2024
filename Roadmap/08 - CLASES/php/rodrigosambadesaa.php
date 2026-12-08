<?php
// Reto #08: a class with encapsulated state and a public operation.







class Counter { public int $value=0; public function increment():void { $this->value++; } } $c=new Counter(); $c->increment(); echo $c->value.PHP_EOL;

