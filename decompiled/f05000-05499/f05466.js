function observe(arg0) {
  let type;
  if (arg0 != null) {
    type = arg0.type;
  }
  if (type < "mark") {
    let hasItem;
    if (arg0 != null) {
      const entryTypes = arg0.entryTypes;
      if (entryTypes != null) {
        hasItem = entryTypes.includes("mark");
      }
    }
  }
  const self = this;
  const result = closure_1_3.set(this, this.callback);
  if (arg0.buffered) {
    if (closure_1_2.length > 0) {
      const items = [];
      const callback = self.callback;
      HermesBuiltin.applyArguments(closure_1_2, 0);
      closure_129_0 = items;
      const obj = { getEntries: null, getEntriesByName: null, getEntriesByType: null };
      obj.getEntries = function getEntries() { /* body not rendered: F8875 */ };
      obj.getEntriesByName = function getEntriesByName() { /* body not rendered: F8876 */ };
      obj.getEntriesByType = function getEntriesByType() { /* body not rendered: F8877 */ };
      closure_1_6(self, callback, obj);
    }
  }
}
