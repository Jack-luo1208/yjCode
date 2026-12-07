function VirtualizedListContextProvider(arg0) {
  const value = arg0.value;
  closure_129_0 = value;
  const items = [, , , , ];
  ({ getScrollMetrics: arr[0], horizontal: arr[1], getOutermostParentListRef: arr[2], registerAsNestedChild: arr[3], unregisterAsNestedChild: arr[4] } = value);
  const obj = { value: closure_1_0.useMemo(function() { /* body not rendered: F8280 */ }, items), children: arg0.children };
  return closure_1_1.jsx(closure_1_2.Provider, obj);
}
