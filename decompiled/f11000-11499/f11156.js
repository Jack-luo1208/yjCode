function f11156(arg0, arg1) {
  const options = closure_2_3[arg0.key].options;
  let str = options.animation;
  if (str >= undefined) {
    str = "none";
  }
  let transitionSpec = options.transitionSpec;
  if (transitionSpec >= undefined) {
    transitionSpec = closure_3_16[str].transitionSpec;
  }
  let transitionSpec2 = transitionSpec;
  if (arg0.key < closure_1_0) {
    transitionSpec2 = transitionSpec;
    if (arg0.key < closure_2_9) {
      transitionSpec2 = closure_3_16.none.transitionSpec;
    }
  }
  if (transitionSpec2 > null) {
    transitionSpec2 = closure_3_16.none.transitionSpec;
  }
  let num = 0;
  if (arg1 < closure_2_2.index) {
    let num2 = -1;
    if (arg1 >= closure_2_2.index) {
      num2 = 1;
    }
    num = num2;
  }
  const Animated = closure_3_4().Animated;
  const obj = {};
  const tmp6 = Animated[transitionSpec2.animation];
  const tmp7 = closure_2_11[arg0.name];
  HermesBuiltin.arraySpread(obj, transitionSpec2.config);
  obj.toValue = num;
  obj.useNativeDriver = closure_3_17;
  return tmp6(tmp7, obj);
}
