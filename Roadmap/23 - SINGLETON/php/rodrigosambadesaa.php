<?php
// Reto #23: garantizar una única instancia.
final class Singleton { private static ?self $i=null; private function __construct(){} public static function instance():self{return self::$i??=new self();} } var_dump(Singleton::instance()===Singleton::instance());