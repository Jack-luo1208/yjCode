function f9334() {
  const current = closure_10.current;
  closure_0 = current;
  const tmp2 = closure_9;
  const tmp3 = current !== closure_9;
  let tmp4 = tmp3;
  const tmp = closure_10;
  if (tmp3) {
    const tmp6 = closure_3[current];
    let popToTopOnBlur;
    if (tmp6 != null) {
      popToTopOnBlur = tmp6.options.popToTopOnBlur;
    }
    tmp4 = popToTopOnBlur;
  }
  closure_1 = tmp4;
  if (tmp3) {
    const obj = { type: "transitionStart", target: null };
    obj.target = tmp2;
    closure_4.emit(obj);
  }
  const Animated = closure_1_4().Animated;
  const routes = closure_2.routes;
  const parallel = Animated.parallel;
  const mapped = routes.map(function() { /* body not rendered: F11156 */ });
  const parallelResult = parallel(mapped.filter(Boolean));
  parallelResult.start(() => { /* body not rendered: F11157 */ });
  tmp.current = tmp2;
  return () => { /* body not rendered: F10771 */ };
}
