function f9586(arg0) {
  const matchDynamicNameResult = closure_2_5.matchDynamicName(arg0);
  if (matchDynamicNameResult) {
    const tmp2 = closure_1_0[matchDynamicNameResult.name];
    delete closure_1_0[tmp.name];
    return tmp2;
  } else {
    return arg0;
  }
}
