function useNavigationHelpers(arg0) {
  let emitter;
  const id = arg0.id;
  closure_0 = id;
  const handleAction = arg0.handleAction;
  closure_1 = handleAction;
  ({ state: closure_2, emitter } = arg0);
  closure_3 = emitter;
  const router = arg0.router;
  closure_4 = router;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_7 = undefined;
  const useResult = closure_2().use(closure_7.NavigationContext);
  closure_5 = useResult;
  const enqueueRoutingIntent = closure_3.useEnqueueRoutingIntent();
  closure_6 = enqueueRoutingIntent;
  closure_7 = closure_4.default(() => { /* body not rendered: F8951 */ });
  const items = [, , , , , ];
  items[0] = enqueueRoutingIntent;
  items[1] = router;
  items[2] = useResult;
  items[3] = emitter.emit;
  items[4] = handleAction;
  items[5] = id;
  const obj = closure_2();
  return obj.useMemo(() => { /* body not rendered: F8952 */ }, items);
}
