<?php
// Reto #09: inheritance and polymorphism with animals.








class Animal { public function speak():string{return '';}} class Dog extends Animal { public function speak():string{return 'guau';}} echo (new Dog())->speak().PHP_EOL;
