function ImperativeRoutingQueueBridge(arg0) {
  const enqueue = arg0.enqueue;
  closure_0 = enqueue;
  const setTransitionMode = arg0.setTransitionMode;
  closure_1 = setTransitionMode;
  const items = [, ];
  items[0] = enqueue;
  items[1] = setTransitionMode;
  const clientLayoutEffect = closure_4.useClientLayoutEffect(() => { /* body not rendered: F8832 */ }, items);
  return null;
}
