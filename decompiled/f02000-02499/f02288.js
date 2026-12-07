function flushPassiveEffects() {
  if (5 < closure_1_354) {
    return false;
  } else {
    closure_1_358 = 0;
    const tmp13 = closure_1_103(closure_1_357);
    const tmp14 = closure_1_3;
    let num = 32;
    const T = closure_1_3.T;
    const tmp10 = closure_1_358;
    const tmp15 = closure_1_435;
    const tmp9 = closure_1_355;
    if (32 <= tmp13) {
      num = tmp13;
    }
    closure_1_435 = num;
    tmp14.T = null;
    const tmp2 = closure_1_359;
    closure_1_359 = null;
    const tmp3 = closure_1_355;
    const tmp4 = closure_1_357;
    closure_1_354 = 0;
    closure_1_355 = null;
    closure_1_356 = null;
    closure_1_357 = 0;
    const tmp5 = closure_1_330;
    if (0 < (closure_1_330 & 6)) {
      const _Error = Error;
      throw Error("Cannot flush passive effects while already rendering.");
    } else {
      closure_1_330 = tmp5 | 4;
      closure_1_325(tmp3.current);
      closure_1_320(tmp3, tmp3.current, tmp4, tmp2);
      closure_1_330 = tmp5;
      closure_1_146(0, false);
      const obj = closure_1_92;
      if (obj) {
        if (typeof obj.onPostCommitFiberRoot === "function") {
          const result = obj.onPostCommitFiberRoot(closure_1_91, tmp3);
        }
      }
      closure_1_435 = tmp15;
      tmp14.T = T;
      closure_1_391(tmp9, tmp10);
    }
  }
}
