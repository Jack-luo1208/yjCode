function ReactServerError(arg0, arg1, arg2, arg3) {
  const tmp1 = new tmp(arg0, new.target);
  tmp1.code = "REACT_SERVER_ERROR";
  tmp1.url = arg1;
  tmp1.statusCode = arg2;
  tmp1.headers = arg3;
  tmp1.name = "ReactServerError";
  return tmp1;
}
