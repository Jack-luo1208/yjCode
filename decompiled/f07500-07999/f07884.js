function pushTryEntry(arg0) {
  const obj = { tryLoc: arg0[0] };
  if (1 in arg0) {
    obj.catchLoc = arg0[1];
  }
  if (2 in arg0) {
    obj.finallyLoc = arg0[2];
    obj.afterLoc = arg0[3];
  }
  const tryEntries = this.tryEntries;
  tryEntries.push(obj);
}
