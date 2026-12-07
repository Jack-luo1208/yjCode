function sizesDiffer(arg0, arg1) {
  const size = arg0 || closure_1_0;
  const size2 = arg1 || closure_1_0;
  let tmp = size !== size2;
  if (tmp) {
    tmp = size.width !== size2.width || size.height !== size2.height;
    const tmp2 = size.width !== size2.width || size.height !== size2.height;
  }
  return tmp;
}
