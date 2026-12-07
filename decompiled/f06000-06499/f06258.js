function LoaderRouteLifecycle(arg0) {
  const path = arg0.path;
  closure_0 = path;
  closure_1 = undefined;
  const useResult = closure_2().use(closure_3.LoaderContext);
  closure_1 = useResult;
  const items = [, ];
  items[0] = useResult;
  items[1] = path;
  const effect = closure_2().useEffect(() => { /* body not rendered: F9283 */ }, items);
  return null;
}
