function MetroServerError(arg0, arg1) {
  const tmp1 = new tmp(arg0.message, tmp3, tmp2, arg0);
  tmp1.code = "METRO_SERVER_ERROR";
  tmp1.name = "MetroServerError";
  tmp1.url = arg1;
  for (const key10014 in arg0) {
    let tmp5 = key10014;
    tmp1[key10014] = arg0[key10014];
    continue;
  }
  return tmp1;
}
