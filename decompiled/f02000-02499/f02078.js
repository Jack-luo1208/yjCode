function recomputePluginOrdering() {
  try {
    const tmp3 = closure_1_64;
    if (tmp3) {
      const tmp4 = closure_1_65;
    }
  } catch (e) {
    for (const key10004 in tmp4) {
      let tmp20 = key10004;
      let tmp21 = closure_1_65;
      let tmp22 = closure_1_65[key10004];
      let tmp23 = closure_1_64;
      let index = closure_1_64.indexOf(key10004);
      if (-1 >= index) {
        let tmp19 = globalThis;
        let _Error6 = Error;
        let str12 = "`.";
        let str13 = "EventPluginRegistry: Cannot inject event plugins that do not exist in the plugin ordering, `";
        throw Error("EventPluginRegistry: Cannot inject event plugins that do not exist in the plugin ordering, `" + (key10004 + "`."));
      } else {
        if (closure_1_66[index]) {
          continue;
        } else if (tmp22.extractEvents) {
          tmp25[index] = tmp22;
          let eventTypes = tmp22.eventTypes;
          let tmp6 = eventTypes;
          let keys = Object.keys();
          if (keys === undefined) {
            continue;
          } else {
            let tmp8 = keys[tmp2];
            while (tmp8 !== undefined) {
              let tmp26 = tmp8;
              let tmp27 = eventTypes[tmp8];
              let tmp28 = closure_1_67;
              if (closure_1_67.hasOwnProperty(tmp8)) {
                let tmp18 = globalThis;
                let _Error5 = Error;
                let str10 = "`.";
                let str11 = "EventPluginRegistry: More than one plugin attempted to publish the same event name, `";
                throw Error("EventPluginRegistry: More than one plugin attempted to publish the same event name, `" + (tmp8 + "`."));
              } else {
                let flag;
                tmp28[tmp8] = tmp27;
                let phasedRegistrationNames = tmp27.phasedRegistrationNames;
                if (phasedRegistrationNames) {
                  let tmp11 = phasedRegistrationNames;
                  flag = true;
                  let keys1 = Object.keys();
                  if (keys1 !== undefined) {
                    flag = true;
                    let tmp13 = keys1[tmp];
                    while (tmp13 !== undefined) {
                      let tmp29 = tmp13;
                      if (!phasedRegistrationNames.hasOwnProperty(tmp13)) {
                        continue;
                      } else {
                        let tmp14 = phasedRegistrationNames[tmp13];
                        if (closure_1_68[tmp14]) {
                          let tmp16 = globalThis;
                          let _Error3 = Error;
                          let str5 = "`.";
                          let str6 = "EventPluginRegistry: More than one plugin attempted to publish the same registration name, `";
                          throw Error("EventPluginRegistry: More than one plugin attempted to publish the same registration name, `" + (tmp14 + "`."));
                        } else {
                          tmp15[tmp14] = tmp22;
                          continue;
                        }
                      }
                      continue;
                    }
                  }
                } else {
                  flag = false;
                  if (tmp27.registrationName) {
                    let registrationName = tmp27.registrationName;
                    if (closure_1_68[registrationName]) {
                      let tmp10 = globalThis;
                      let _Error2 = Error;
                      let str3 = "`.";
                      let str4 = "EventPluginRegistry: More than one plugin attempted to publish the same registration name, `";
                      throw Error("EventPluginRegistry: More than one plugin attempted to publish the same registration name, `" + (registrationName + "`."));
                    } else {
                      tmp9[registrationName] = tmp22;
                      flag = true;
                    }
                  }
                }
                if (flag) {
                  continue;
                } else {
                  let tmp17 = globalThis;
                  let _Error4 = Error;
                  let str7 = "EventPluginRegistry: Failed to publish event `";
                  let str8 = "` for plugin `";
                  let str9 = "`.";
                  throw Error("EventPluginRegistry: Failed to publish event `" + tmp8 + "` for plugin `" + key10004 + "`.");
                }
              }
            }
          }
          continue;
        } else {
          let tmp5 = globalThis;
          let _Error = Error;
          let str = "` does not.";
          let str2 = "EventPluginRegistry: Event plugins must implement an `extractEvents` method, but `";
          throw Error("EventPluginRegistry: Event plugins must implement an `extractEvents` method, but `" + (key10004 + "` does not."));
        }
        continue;
      }
    }
  }
}
