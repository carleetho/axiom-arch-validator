import useRepository from '../hooks/useRepository';

// Assets from Figma - Dark Theme (Updated)
const imgVector = "https://www.figma.com/api/mcp/asset/4a0efe06-4d41-4579-b6ae-cc4f5ccac1da";
const imgIcon = "https://www.figma.com/api/mcp/asset/d638fd2d-ca73-41ab-bf65-2b3fbe99acc5";
const imgIcon1 = "https://www.figma.com/api/mcp/asset/d461deb9-874f-44b5-b1db-4a586ce110a7";
const imgIcon2 = "https://www.figma.com/api/mcp/asset/7923bec0-ac8a-4fe5-b44f-bc0cc9984f8d";
const imgIcon3 = "https://www.figma.com/api/mcp/asset/bc33bf79-0477-4724-a61c-609f4d29ad0e";
const imgIcon4 = "https://www.figma.com/api/mcp/asset/4891cae3-483b-435f-b1e7-7054161ea5b2";
const imgIcon5 = "https://www.figma.com/api/mcp/asset/6ba09362-a743-4af3-9071-58ef3ef29d80";
const imgIcon6 = "https://www.figma.com/api/mcp/asset/de9c12f0-b17f-4676-80da-eeb5c8869274";
const imgIcon7 = "https://www.figma.com/api/mcp/asset/0fcba181-282f-4ed4-af8e-47c81d132e68";
const imgIcon8 = "https://www.figma.com/api/mcp/asset/653bcb89-db1d-46d1-91be-de9df27f08c5";
const imgIcon9 = "https://www.figma.com/api/mcp/asset/9f4daf8e-8cb1-4d84-aa8c-a8a6aa97d737";
const imgIcon10 = "https://www.figma.com/api/mcp/asset/3ae91972-a6d3-486c-ab59-7b5adab1766f";
const imgIcon11 = "https://www.figma.com/api/mcp/asset/10865c58-5d4f-4ee6-a7e2-15d05863ded5";
const imgIcon12 = "https://www.figma.com/api/mcp/asset/8fb326e6-d503-4a29-9b3d-b68dc4d4fba5";
const imgIcon13 = "https://www.figma.com/api/mcp/asset/aede8049-8b02-4902-a2bd-67be687d19c6";

export default function ReadOnlyControlPanel() {
  const {
    repoInfo,
    validationItems,
    detectedModules,
    localPath,
    selectLocalFolder,
    clearConnection,
  } = useRepository();

  const formatValue = (value: string | null | undefined): string => {
    return value || '—';
  };

  return (
    <div className="pt-[140px] px-6 pb-8 flex flex-col gap-6 items-start w-full max-w-[1152px] mx-auto" data-name="WorkspaceView" data-node-id="2:238">
        {/* Title Section */}
        <div className="flex flex-col gap-2 items-start relative w-full" data-name="Container" data-node-id="2:239">
          <div className="h-9 relative w-full" data-name="Heading 1" data-node-id="2:240">
            <p className="font-roboto font-bold leading-9 text-[#f8f8f2] text-3xl" data-node-id="2:241">
              Workspace / Repo Connector
            </p>
          </div>
          <div className="h-6 relative w-full" data-name="Paragraph" data-node-id="2:242">
            <p className="font-roboto font-normal leading-6 text-[#f8f8f2] text-base" data-node-id="2:243">
              Local BudgetPro repository connection and validation
            </p>
          </div>
        </div>

        {/* Connection Status Card */}
        <div className="border-2 border-[#f8f8f2] flex flex-col items-start pb-0.5 pt-[26px] px-[26px] relative rounded-lg w-full" data-name="Container" data-node-id="2:244">
          <div className="flex flex-col gap-4 items-start relative w-full" data-name="Container" data-node-id="2:245">
            <div className="border-b border-[#f8f8f2] flex gap-3 h-[65px] items-center pb-px relative w-full" data-name="Container" data-node-id="2:246">
              <div className={`border-2 h-12 relative rounded-lg px-4 py-2 ${repoInfo.isConnected ? 'border-[#a6e22e]' : 'border-[#999]'}`} data-name="Container" data-node-id="2:247">
                <p className={`font-roboto font-bold leading-7 text-lg ${repoInfo.isConnected ? 'text-[#a6e22e]' : 'text-[#999]'}`} data-node-id="2:248">
                  {repoInfo.isConnected ? 'CONNECTED' : 'NOT CONNECTED'}
                </p>
              </div>
              <div className="flex-1 h-11 relative" data-name="Container" data-node-id="2:249">
                <div className="flex flex-col items-start relative w-full h-full">
                  <div className="h-5 relative w-full" data-name="Container" data-node-id="2:250">
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:251">
                      Detected Project
                    </p>
                  </div>
                  <div className="h-6 relative w-full" data-name="Container" data-node-id="2:252">
                    <p className="font-roboto font-semibold leading-6 text-[#f8f8f2] text-base" data-node-id="2:253">
                      {formatValue(repoInfo.detectedProject)}
                    </p>
                  </div>
                </div>
              </div>
            </div>
            <div className="relative w-full" data-name="Container" data-node-id="2:254">
              <div className="flex flex-col gap-1 items-start w-full mb-4" data-name="Container" data-node-id="2:255">
                <div className="h-5 relative w-full" data-name="Container" data-node-id="2:256">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:257">
                    Root Path (Local)
                  </p>
                </div>
                <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:258">
                  <p className="font-cousine leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:259">
                    {formatValue(repoInfo.rootPath)}
                  </p>
                </div>
              </div>
              <div className="flex flex-col gap-1 items-start w-full mb-4" data-name="Container" data-node-id="2:260">
                <div className="h-5 relative w-full" data-name="Container" data-node-id="2:261">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:262">
                    Git Remote Origin (Read-only)
                  </p>
                </div>
                <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:263">
                  <p className="font-cousine leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:264">
                    {formatValue(repoInfo.remoteOrigin)}
                  </p>
                </div>
              </div>
              <div className="grid grid-cols-2 gap-4 w-full mb-4" data-name="Container" data-node-id="2:265">
                <div className="flex flex-col gap-1 items-start" data-name="Container" data-node-id="2:265">
                  <div className="h-5 relative w-full flex items-center gap-1" data-name="Container" data-node-id="2:266">
                    <div className="w-3 h-3 relative shrink-0" data-name="Icon" data-node-id="2:267">
                      <img alt="" className="block max-w-none w-full h-full object-contain" src={imgIcon8} />
                    </div>
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:272">
                      Branch
                    </p>
                  </div>
                  <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:273">
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:274">
                      {formatValue(repoInfo.branch)}
                    </p>
                  </div>
                </div>
                <div className="flex flex-col gap-1 items-start" data-name="Container" data-node-id="2:275">
                  <div className="h-5 relative w-full flex items-center gap-1" data-name="Container" data-node-id="2:276">
                    <div className="w-3 h-3 relative shrink-0" data-name="Icon" data-node-id="2:277">
                      <img alt="" className="block max-w-none w-full h-full object-contain" src={imgIcon9} />
                    </div>
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:281">
                      Commit
                    </p>
                  </div>
                  <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:282">
                    <p className="font-cousine leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:283">
                      {formatValue(repoInfo.commit)}
                    </p>
                  </div>
                </div>
              </div>
              <div className="grid grid-cols-2 gap-4 w-full" data-name="Container" data-node-id="2:284">
                <div className="flex flex-col gap-1 items-start" data-name="Container" data-node-id="2:284">
                  <div className="h-5 relative w-full" data-name="Container" data-node-id="2:285">
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:286">
                      Dirty State
                    </p>
                  </div>
                  <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:287">
                    <p className="font-roboto font-semibold leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:288">
                      {repoInfo.dirtyState === 'CLEAN' ? 'CLEAN' : repoInfo.dirtyState === 'DIRTY' ? 'DIRTY' : '—'}
                    </p>
                  </div>
                </div>
                <div className="flex flex-col gap-1 items-start" data-name="Container" data-node-id="2:289">
                  <div className="h-5 relative w-full" data-name="Container" data-node-id="2:290">
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:291">
                      Last Sync Timestamp
                    </p>
                  </div>
                  <div className="border border-[#f8f8f2] h-[38px] relative rounded w-full flex items-center px-3 overflow-hidden" data-name="Container" data-node-id="2:292">
                    <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:293">
                      {formatValue(repoInfo.lastSyncTimestamp)}
                    </p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>

        {/* Select Local Repository Card */}
        <div className="border border-[#f8f8f2] flex flex-col gap-4 items-start pb-px pt-[25px] px-[25px] relative rounded-lg w-full" data-name="Container" data-node-id="2:294">
          <div className="h-[31.2px] relative w-full flex items-center gap-2" data-name="Heading 2" data-node-id="2:295">
            <div className="w-5 h-5 relative shrink-0" data-name="Icon" data-node-id="2:296">
              <img alt="" className="block max-w-none w-full h-full object-contain" src={imgIcon10} />
            </div>
            <p className="font-roboto font-semibold leading-[31.2px] text-[#f8f8f2] text-2xl" data-node-id="2:298">
              Select Local Repository
            </p>
          </div>
          <div className="relative w-full" data-name="Container" data-node-id="2:299">
            <div className="flex flex-col gap-2 items-start w-full mb-4" data-name="Container" data-node-id="2:300">
              <div className="h-5 relative w-full" data-name="Label" data-node-id="2:301">
                <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:302">
                  Local Filesystem Path
                </p>
              </div>
              <div className="border border-[#f8f8f2] flex h-[38px] items-center overflow-hidden px-4 py-2 relative rounded w-full" data-name="Text Input" data-node-id="2:303">
                <p className="font-cousine leading-normal text-[#f8f8f2] text-sm truncate" data-node-id="2:304">
                  {formatValue(localPath)}
                </p>
              </div>
            </div>
            <div className="flex gap-3 items-start w-full" data-name="Container" data-node-id="2:305">
              <button 
                onClick={selectLocalFolder}
                className="h-[42px] rounded bg-[#1a1a1a] relative flex items-center justify-center cursor-pointer hover:bg-[#2a2a2a] transition-colors px-6"
                data-name="Button" 
                data-node-id="2:306"
              >
                <div className="absolute left-6 w-4 h-4" data-name="Icon" data-node-id="2:307">
                  <img alt="Folder" className="block max-w-none w-full h-full object-contain" src={imgIcon11} />
                </div>
                <p className="font-roboto font-medium leading-6 text-base text-center text-white ml-6" data-node-id="2:309">
                  Select Local BudgetPro Folder
                </p>
              </button>
              <button 
                onClick={clearConnection}
                className="border border-[#f8f8f2] h-[42px] relative rounded cursor-pointer hover:bg-[#3e3e3a] transition-colors px-4 flex items-center"
                data-name="Button" 
                data-node-id="2:310"
              >
                <p className="font-roboto font-medium leading-6 text-[#f8f8f2] text-base text-center" data-node-id="2:311">
                  Clear Connection
                </p>
              </button>
            </div>
          </div>
        </div>

        {/* Repo URL Card */}
        <div className="border border-[#f8f8f2] relative rounded-lg w-full p-6" data-name="Container" data-node-id="2:312">
          <div className="h-[31.2px] relative w-full mb-4" data-name="Heading 2" data-node-id="2:313">
            <p className="font-roboto font-semibold leading-[31.2px] text-[#f8f8f2] text-2xl" data-node-id="2:314">
              Repo URL (metadata only)
            </p>
          </div>
          <div className="h-5 relative w-full mb-4" data-name="Paragraph" data-node-id="2:315">
            <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:316">
              For display/verification only. This does not establish a connection.
            </p>
          </div>
          <div className="border border-[#f8f8f2] flex h-[38px] items-center overflow-hidden px-4 py-2 rounded w-full mb-4" data-name="Text Input" data-node-id="2:317">
            <p className="font-cousine leading-normal text-[#f8f8f2] text-sm truncate" data-node-id="2:318">
              {formatValue(repoInfo.remoteOrigin)}
            </p>
          </div>
          <div className="border border-[#f8f8f2] h-[46px] rounded w-full flex items-center px-3" data-name="Container" data-node-id="2:319">
            <div className="w-4 h-4 relative mr-3 shrink-0" data-name="Icon" data-node-id="2:320">
              <img alt="Warning" className="block max-w-none w-full h-full object-contain" src={imgIcon12} />
            </div>
            <div className="h-5 flex items-center gap-2 flex-1 min-w-0" data-name="Container" data-node-id="2:324">
              <p className="font-roboto font-bold leading-5 text-[#f8f8f2] text-sm whitespace-nowrap" data-name="Bold Text" data-node-id="2:326">
                Remote URLs are not executable targets.
              </p>
              <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm truncate" data-node-id="2:327">
                Clone locally and select the folder above.
              </p>
            </div>
          </div>
        </div>

        {/* BudgetPro Validation Checklist */}
        {validationItems.length > 0 && (
          <div className="border border-[#f8f8f2] flex flex-col gap-4 items-start pb-px pt-[25px] px-[25px] relative rounded-lg w-full" data-name="Container" data-node-id="2:328">
            <div className="h-[31.2px] relative w-full" data-name="Heading 2" data-node-id="2:329">
              <p className="font-roboto font-semibold leading-[31.2px] text-[#f8f8f2] text-2xl" data-node-id="2:330">
                BudgetPro Validation Checklist
              </p>
            </div>
            <div className="flex flex-col gap-3 items-start relative w-full" data-name="Container" data-node-id="2:331">
              {validationItems.map((item, index) => (
                <div key={index} className="border border-[#f8f8f2] flex flex-col items-start pb-px pt-[17px] px-[17px] relative rounded-lg w-full min-h-[166px]" data-name="ValidationItem" data-node-id={`2:${332 + index}`}>
                  <div className="h-[132px] relative w-full" data-name="Container">
                    <div className="absolute left-0 w-5 h-5 top-0.5" data-name="Icon">
                      <img alt="Check" className="block max-w-none w-full h-full object-contain" src={imgIcon13} />
                    </div>
                    <div className="flex flex-col gap-2 h-[132px] items-start left-8 relative w-full pr-2" data-name="Container">
                      <div className="h-6 relative w-full" data-name="Container">
                        <p className="font-roboto font-medium leading-6 text-[#f8f8f2] text-base" data-name="Title">
                          {item.name}
                        </p>
                      </div>
                      <div className="flex flex-col gap-1 items-start relative w-full" data-name="Container">
                        <div className="h-12 relative w-full" data-name="Container">
                          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm mb-1" data-name="Text">
                            Expected:
                          </p>
                          <div className="h-6 left-0 rounded relative w-full bg-[#3e3e3a] flex items-center px-2 overflow-hidden" data-name="Container">
                            <p className="font-cousine leading-4 text-[#f8f8f2] text-xs truncate" data-name="Path">
                              {item.expected}
                            </p>
                          </div>
                        </div>
                        <div className="h-12 relative w-full" data-name="Container">
                          <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm mb-1" data-name="Text">
                            Detected:
                          </p>
                          <div className="h-6 left-0 rounded relative w-full bg-[#3e3e3a] flex items-center px-2 overflow-hidden" data-name="Container">
                            <p className="font-cousine leading-4 text-[#f8f8f2] text-xs truncate" data-name="Path">
                              {item.detected}
                            </p>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
              ))}
            </div>

            {/* Detected Modules Section */}
            {detectedModules.length > 0 && (
              <div className="border-t border-[#f8f8f2] flex flex-col gap-2 items-start pt-[17px] relative w-full" data-name="Container" data-node-id="2:410">
                <div className="h-5 relative w-full" data-name="Container" data-node-id="2:411">
                  <p className="font-roboto font-normal leading-5 text-[#f8f8f2] text-sm" data-node-id="2:412">
                    Detected BudgetPro Modules
                  </p>
                </div>
                <div className="h-7 relative w-full flex gap-2 flex-wrap" data-name="Container" data-node-id="2:413">
                  {detectedModules.map((module, index) => (
                    <div key={index} className="h-7 rounded-full border border-[#f8f8f2] px-3 flex items-center" data-name="Text">
                      <p className="font-roboto font-medium leading-5 text-[#f8f8f2] text-sm" data-name="Module">
                        {module.name}
                      </p>
                    </div>
                  ))}
                </div>
              </div>
            )}
          </div>
        )}
    </div>
  );
}
