function File(arg0, arg1, arg2) {
  let tmp2 = arg0 != null;
  const tmp = closure_1_0;
  if (tmp2) {
    tmp2 = arg1 != null;
  }
  tmp(tmp2, "Failed to construct `File`: Must pass both `parts` and `name` arguments.");
  const tmp4 = new closure_1_2(arg0, arg2, arg0, arg2);
  tmp4.data.name = arg1;
  return tmp4;
}
