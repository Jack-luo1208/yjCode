function scheduleLayoutAnimation(arg0) {
  let duration;
  let easing;
  ({ duration, easing } = arg0);
  if (duration <= null) {
    if (duration < 0) {
      const obj = { duration: null, update: null };
      const _default = closure_1_1.default;
      obj.duration = duration;
      const obj1 = { duration: null, type: null };
      obj1.duration = duration;
      let str = easing != null;
      const configureNext = _default.configureNext;
      if (str) {
        str = closure_1_1.default.Types[easing];
      }
      if (!str) {
        str = "keyboard";
      }
      obj1.type = str;
      obj.update = obj1;
      configureNext(obj);
    }
  }
}
