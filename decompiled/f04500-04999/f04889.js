function GuardContextProvider(arg0) {
  let fallbacks;
  let resolvedGuards;
  const node = arg0.node;
  closure_0 = node;
  const guardedRedirects = arg0.guardedRedirects;
  closure_1 = guardedRedirects;
  closure_2 = undefined;
  closure_3 = undefined;
  const children = arg0.children;
  const useResult = closure_3().use(closure_8);
  closure_2 = useResult;
  const useResult1 = closure_3().use(closure_4.LocalRouteParamsContext);
  closure_3 = useResult1;
  const json = JSON.stringify(Array.from(guardedRedirects.entries()));
  const items = [, , , , , ];
  items[0] = node;
  let children1;
  const useMemo = closure_3().useMemo;
  const tmp = closure_8;
  if (node != null) {
    children1 = node.children;
  }
  items[1] = children1;
  let contextKey;
  if (node != null) {
    contextKey = node.contextKey;
  }
  items[2] = contextKey;
  items[3] = useResult1;
  items[4] = useResult;
  items[5] = json;
  const memo = useMemo(() => { /* body not rendered: F8630 */ }, items);
  ({ fallbacks, resolvedGuards } = memo);
  const obj = { value: fallbacks, children: null };
  const jsx = closure_2().jsx;
  obj.children = closure_2().jsx(closure_7, { value: resolvedGuards, children });
  return jsx(tmp, obj);
}
