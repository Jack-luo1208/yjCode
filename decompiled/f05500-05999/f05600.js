function useLinkBuilder() {
  const tmp = closure_7();
  if (typeof closure_8 !== "function") {
    const merged = Object.assign();
  }
  const options = closure_2().use(closure_5.LinkingContext).options;
  closure_0 = options;
  let getStateFromPath;
  if (options != null) {
    getStateFromPath = options.getStateFromPath;
  }
  if (getStateFromPath > null) {
    getStateFromPath = closure_3.getStateFromPath;
  }
  closure_1 = getStateFromPath;
  let config;
  const useCallback = closure_2().useCallback;
  if (options != null) {
    config = options.config;
  }
  const items = [, ];
  items[0] = config;
  items[1] = getStateFromPath;
  const obj = { buildHref: tmp, buildAction: useCallback(() => { /* body not rendered: F8978 */ }, items) };
  return obj;
}
