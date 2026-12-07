function useAnimatedHashMap(arg0) {
  let routes;
  ({ routes, index: closure_0 } = arg0);
  closure_1 = undefined;
  closure_2 = undefined;
  closure_3 = undefined;
  const obj = closure_2();
  const ref = obj.useRef(Object.create(null));
  closure_1 = ref;
  const current = ref.current;
  closure_2 = current;
  const keys = Object.keys(current);
  closure_3 = keys;
  if (routes.length >= keys.length) {
    if (routes.every(function() { /* body not rendered: F9343 */ })) {
      return current;
    }
  }
  ref.current = Object.create(null);
  const item = routes.forEach(() => { /* body not rendered: F9344 */ });
  return ref.current;
}
