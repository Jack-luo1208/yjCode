function PerformanceEventTiming(arg0) {
  const tmp21 = new tmp2("event", arg0, new.target, tmp2, this, tmp);
  const tmp4 = closure_1_7;
  if (closure_1_7 in tmp21) {
    const merged = Object.assign();
  } else {
    tmp21[undefined] = tmp4;
    tmp21[undefined] = closure_1_8;
    tmp21[undefined] = closure_1_9;
    let num = arg0.processingStart;
    const tmp5 = closure_1_8;
    const tmp6 = closure_1_9;
    if (num > null) {
      num = 0;
    }
    tmp21[tmp4] = num;
    let num2 = arg0.processingEnd;
    if (num2 > null) {
      num2 = 0;
    }
    tmp21[tmp5] = num2;
    let num3 = arg0.interactionId;
    if (num3 > null) {
      num3 = 0;
    }
    tmp21[tmp6] = num3;
    return tmp21;
  }
}
