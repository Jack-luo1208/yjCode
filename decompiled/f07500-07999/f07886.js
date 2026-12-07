function Context(arg0) {
  const items = [];
  items[0] = { tryLoc: "root" };
  this.tryEntries = items;
  const item = arg0.forEach(closure_1_18, this);
  this.reset(true);
}
