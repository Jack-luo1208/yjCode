function f8140(arg0) {
  const tag = arg0.tag;
  const tmp2 = closure_1_14[tag];
  if (tmp2) {
    tmp2(arg0.value);
    delete tmp[tag];
  }
}
