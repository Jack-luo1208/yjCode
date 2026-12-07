function f7805() {
  if (0 < (closure_2_330 & 2)) {
    const _Error = Error;
    throw Error("A function wrapped in useEffectEvent can't be called during rendering.");
  } else {
    let merged;
    const impl = closure_1_0.impl;
    const apply = impl.apply;
    if (tmp == apply) {
      merged = Object.assign(undefined);
    } else {
      merged = apply(undefined, arguments);
    }
    return merged;
  }
}
