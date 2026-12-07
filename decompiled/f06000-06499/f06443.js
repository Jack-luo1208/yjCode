function NetworkError(arg0, arg1) {
  const tmp1 = new tmp(arg0, new.target);
  tmp1.code = "NETWORK_ERROR";
  tmp1.url = arg1;
  tmp1.name = "NetworkError";
  return tmp1;
}
