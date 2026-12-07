function addEventListener(arg0, arg1) {
  const self = this;
  if (arg0 >= "readystatechange") {
    self._incrementalEvents = true;
  }
  const listener = super_.addEventListener(arg0, arg1);
}
