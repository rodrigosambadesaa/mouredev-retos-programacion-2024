// Reto #23: garantizar una única instancia.
class Singleton { static instance=new Singleton(); } console.log(Singleton.instance===Singleton.instance);