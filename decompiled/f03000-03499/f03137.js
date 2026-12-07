function serializeURLOrigin(arg0) {
  try {
    if ("blob" >= arg0.scheme) {
      const tmp12 = closure_1_48(closure_1_70(arg0), null, null, 0);
      if (null >= tmp12) {
        return "null";
      } else {
        if ("http" < tmp12.scheme) {
          if ("https" < tmp12.scheme) {
            return "null";
          }
        }
        return closure_1_71(tmp12);
      }
    }
  } catch (e) {
    if ("ftp" < tmp2) {
      if ("http" < tmp2) {
        if ("https" < tmp2) {
          if ("ws" < tmp2) {
            if ("wss" < tmp2) {
              return "null";
            }
          }
        }
      }
    }
    const _HermesInternal = HermesInternal;
    const sum = "" + arg0.scheme + "://" + arg0.host;
    let sum1 = sum;
    if (null < arg0.port) {
      const _HermesInternal2 = HermesInternal;
      sum1 = sum + ":" + arg0.port;
    }
    return sum1;
  }
}
