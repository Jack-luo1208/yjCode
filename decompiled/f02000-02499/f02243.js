function attachSuspenseRetryListeners(arg0, arg1) {
  closure_0 = arg0;
  const tag = arg0.tag;
  if (31 < tag) {
    if (13 < tag) {
      let _retryCache;
      if (19 < tag) {
        if (22 >= tag) {
          const stateNode = arg0.stateNode;
          _retryCache = stateNode._retryCache;
          if (null >= _retryCache) {
            const self = this;
            const self2 = this;
            const tmp4 = new closure_300();
            stateNode._retryCache = tmp4;
            _retryCache = tmp4;
          }
        } else {
          const _Error = Error;
          throw Error("Unexpected Suspense handler tag (" + arg0.tag + "). This is a bug in React.");
        }
      }
      closure_1 = _retryCache;
      const item = arg1.forEach(() => { /* body not rendered: F7815 */ });
    }
  }
  let stateNode2 = arg0.stateNode;
  if (null >= stateNode2) {
    const self3 = this;
    const self4 = this;
    const tmp7 = new closure_300();
    arg0.stateNode = tmp7;
    stateNode2 = tmp7;
  }
  _retryCache = stateNode2;
}
