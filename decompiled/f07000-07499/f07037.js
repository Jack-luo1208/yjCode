function useRouterConfig(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  const expoConfig = closure_2().default.expoConfig;
  let router;
  if (expoConfig != null) {
    const extra = expoConfig.extra;
    if (extra != null) {
      router = extra.router;
    }
  }
  closure_3 = router;
  const items = [, , , ];
  items[0] = router;
  items[1] = arg0;
  items[2] = arg1;
  items[3] = arg2;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9695 */ }, items);
  const effect = closure_3().useEffect(() => { /* body not rendered: F9696 */ }, []);
  return memo;
}
