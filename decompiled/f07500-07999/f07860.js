function f7860() {
  let has;
  let obj;
  let tmp;
  try {
    tmp = closure_1_2;
    has = closure_2_2.has;
    obj = closure_2_2;
  } catch (e) {
    if (has(tmp)) {
      obj.delete(tmp);
    } else {
      closure_1_0.apply(undefined, closure_1_1);
    }
  }
}
