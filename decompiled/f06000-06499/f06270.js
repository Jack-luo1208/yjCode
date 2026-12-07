function execute(arg0, arg1) {
  const self = this;
  closure_3 = this;
  closure_1 = arg0;
  if (arg1) {
    const fetchers = self.fetchers;
    const result = fetchers.set(arg0, arg1);
  }
  const active = self.active;
  const value = active.get(arg0);
  closure_2 = value;
  const fetchers2 = self.fetchers;
  const value1 = fetchers2.get(arg0);
  if (value) {
    if (value1) {
      if (!value.controller) {
        const _AbortController = AbortController;
        const self2 = this;
        const self3 = this;
        const abortController = new AbortController();
        closure_0 = abortController;
        value.controller = abortController;
        const obj = { signal: null };
        obj.signal = abortController.signal;
        const tmp3Result = value1(arg0, obj);
        tmp3Result.then(() => { /* body not rendered: F9288 */ }, function() { /* body not rendered: F9289 */ });
      }
    }
  }
}
