function BrowserHistorySync(arg0) {
  const adapter = arg0.adapter;
  closure_129_0 = adapter;
  closure_129_1 = undefined;
  const enqueueRoutingIntent = closure_1_3.useEnqueueRoutingIntent();
  closure_129_1 = enqueueRoutingIntent;
  const items = [, ];
  items[0] = adapter;
  items[1] = enqueueRoutingIntent;
  const effect = closure_1_2().useEffect(() => { /* body not rendered: F9539 */ }, items);
  return null;
}
