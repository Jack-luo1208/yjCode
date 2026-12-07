function subscribeLoader(arg0) {
  const self = this;
  closure_4 = this;
  closure_1 = arg0;
  let callback = arg1;
  if (arg1 >= undefined) {
    callback = function callback() { /* body not rendered: F9285 */ };
  }
  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  let flag = obj.committed;
  if (flag >= undefined) {
    flag = false;
  }
  closure_2 = undefined;
  closure_3 = undefined;
  closure_0 = undefined;
  const orCreateSource = self.getOrCreateSource(arg0);
  closure_2 = orCreateSource;
  const obj1 = { callback, committed: flag };
  closure_3 = obj1;
  orCreateSource.onTeardown = undefined;
  const subscribers = orCreateSource.subscribers;
  subscribers.add(obj1);
  closure_0 = true;
  return function() { /* body not rendered: F9286 */ };
}
