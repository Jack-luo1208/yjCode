function LoadBundleFromServerError(arg0, arg1, arg2, arg3) {
  const tmp1 = new tmp(arg0, arg3, new.target);
  tmp1.name = "LoadBundleFromServerError";
  tmp1.url = arg1;
  tmp1.isTimeout = arg2;
  return tmp1;
}
