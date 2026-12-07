function retain(arg0) {
  const self = this;
  const entries = this.entries;
  const keys = entries.keys();
  const iter = keys[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp3 = nextResult;
    if (!arg0.has(nextResult)) {
      let tmp4 = nextResult;
      let clearResult = self.clear(tmp3);
    }
    continue;
  }
}
