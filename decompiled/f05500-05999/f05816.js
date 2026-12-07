function useTabsHost(arg0) {
  let onTabSelected;
  ({ componentNodeRef: closure_0, onTabSelected } = arg0);
  closure_1 = onTabSelected;
  closure_2 = undefined;
  const _default = closure_0.default;
  closure_2 = _default.useRef(-1);
  const _default2 = closure_0.default;
  const effect = _default2.useEffect(function() { /* body not rendered: F9035 */ }, []);
  const items = [];
  const _default3 = closure_0.default;
  items[0] = onTabSelected;
  const obj = { onTabSelected: _default3.useCallback(function() { /* body not rendered: F9036 */ }, items) };
  return obj;
}
