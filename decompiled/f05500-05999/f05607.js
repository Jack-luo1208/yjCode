function useLinkTo() {
  const obj = closure_1_2();
  const context = obj.useContext(closure_1_3.NavigationContainerRefContext);
  closure_129_0 = context;
  const buildAction = closure_1_4.useBuildAction();
  closure_129_1 = buildAction;
  const items = [, ];
  items[0] = buildAction;
  items[1] = context;
  const obj2 = closure_1_2();
  return obj2.useCallback(() => { /* body not rendered: F8981 */ }, items);
}
