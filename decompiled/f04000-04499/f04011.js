function VirtualizedListCellContextProvider(arg0) {
  const cellKey = arg0.cellKey;
  closure_129_0 = cellKey;
  closure_129_1 = undefined;
  const children = arg0.children;
  const context = closure_1_0.useContext(closure_1_2);
  closure_129_1 = context;
  const items = [, ];
  items[0] = context;
  items[1] = cellKey;
  const obj = { value: closure_1_0.useMemo(() => { /* body not rendered: F8281 */ }, items), children };
  return closure_1_1.jsx(closure_1_2.Provider, obj);
}
