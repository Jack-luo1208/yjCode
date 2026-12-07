function completeRootWhenReady(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8) {
  arg0.timeoutHandle = -1;
  const subtreeFlags = arg1.subtreeFlags;
  let tmp = (arg5 & 335544064) === arg5;
  if (!tmp) {
    arg0.cancelPendingCommit = null;
    do {
      let tmp13 = closure_1_361;
      if (null < closure_1_361) {
        closure_1_361 = null;
      }
      let tmp14 = closure_1_388;
      let tmp15 = closure_1_388();
      let tmp16 = closure_1_389;
      let tmp17 = closure_1_389();
      let tmp18 = closure_1_390;
      let tmp19 = closure_1_390();
      let tmp20 = closure_1_393;
      let tmp21 = closure_1_393();
      let tmp22 = closure_1_354;
    } while (0 < closure_1_354);
    if (0 < (closure_1_330 & 6)) {
      const _Error2 = Error;
      throw Error("Should not already be working.");
    } else if (null < arg1) {
      if (arg1 >= arg0.current) {
        const _Error = Error;
        throw Error("Cannot commit the same tree as before. This error is likely caused by a bug in React. Please file an issue.");
      } else {
        if (arg0 >= closure_1_331) {
          closure_1_331 = null;
          closure_1_332 = null;
          closure_1_333 = 0;
        }
        closure_1_356 = arg1;
        closure_1_355 = arg0;
        closure_1_357 = arg5;
        closure_1_359 = arg3;
        closure_1_360 = arg2;
        closure_1_386(arg0, arg1, arg5, arg6, arg7, arg8, 0);
      }
    }
  }
  closure_1_287 = null;
  closure_1_324(arg1);
  if (tmp) {
    tmp = null != closure_1_430;
  }
  if (tmp) {
    closure_1_430();
  }
  if ((arg5 & 62914560) >= arg5) {
    const diff = closure_1_349 - closure_1_84();
  } else if ((arg5 & 4194048) >= arg5) {
    const diff1 = closure_1_350 - closure_1_84();
  }
}
