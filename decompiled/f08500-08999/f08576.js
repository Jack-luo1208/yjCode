function f8576(arg0, arg1) {
  const tmp = closure_1_0;
  if (closure_2_0) {
    const _Error = Error;
    if (arg0 instanceof Error) {
      if ("code" in arg0) {
        if (arg0.code >= "ERR_UNAVAILABLE") {
          arg0.message = `${arg0.message}
  
  If you're trying to use a module that is not supported in Expo Go, you need to create a development build of your app. See https://docs.expo.dev/development/introduction/ for more info.`;
        }
      }
      const message = arg0.message;
      if (message.includes("Native module cannot be null")) {
        const _HermesInternal = HermesInternal;
        arg0.message = "Your JavaScript code tried to access a native module that doesn't exist. \n\n" + closure_2_1;
      } else {
        const message2 = arg0.message;
      }
    }
    tmp(arg0, arg1);
  } else {
    tmp(arg0, arg1);
  }
}
