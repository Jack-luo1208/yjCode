function finish(arg0) {
  const self = this;
  let diff = this.tryEntries.length - 1;
  if (0 <= diff) {
    while (self.tryEntries[diff].finallyLoc < arg0) {
      diff = diff - 1;
    }
    self.complete(self.tryEntries[diff].completion, self.tryEntries[diff].afterLoc);
    const tmp5 = self.tryEntries[diff].completion || {};
    tmp5.type = "normal";
    delete tmp5["arg"];
    self.tryEntries[diff].completion = tmp5;
    return closure_1_11;
  }
}
