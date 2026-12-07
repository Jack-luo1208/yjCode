function f7952(arg0, arg1) {
  this.message = arg0;
  this.name = arg1;
  this.stack = Error(arg0).stack;
}
