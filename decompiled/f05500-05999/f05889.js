function useRouterActions() {
  const enqueueRoutingIntent = closure_4.useEnqueueRoutingIntent();
  closure_0 = enqueueRoutingIntent;
  const setRoutingTransitionMode = closure_4.useSetRoutingTransitionMode();
  closure_1 = setRoutingTransitionMode;
  const items = [, ];
  items[0] = enqueueRoutingIntent;
  items[1] = setRoutingTransitionMode;
  return closure_2().useMemo(() => { /* body not rendered: F9061 */ }, items);
}
