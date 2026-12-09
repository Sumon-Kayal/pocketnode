# Indian General Public License (IGPL) 1.0

**Unified Technology Copyleft and Fair Redistribution**

| Document information | Details |
| --- | --- |
| Version | 1.0-draft.5 |
| Status | Experimental discussion draft — not effective for production adoption |
| Classification | Source-available reciprocal licence; not OSI-approved |
| Scope | Software, firmware, hardware designs, engineering and manufacturing materials |
| Proposed governing law | India, subject to mandatory applicable law |

> **Important:** This is an experimental private licensing proposal, not a Government of India licence, a version of the GNU GPL, or a legally reviewed instrument. The terms below describe the proposed operative licence if lawfully adopted by a rights holder. Merely publishing this discussion draft does not license a project under it. Obtain qualified intellectual-property and contract-law review before adoption or production distribution.

## Contents

- [0. Purpose](#0-purpose)
- [1. Definitions](#1-definitions)
- [2. Grant and acceptance](#2-grant-and-acceptance)
- [3. Fair redistribution and commercial use](#3-fair-redistribution-and-commercial-use)
- [4. Corresponding Source and reproducibility](#4-corresponding-source-and-reproducibility)
- [5. Reciprocity and upstream contribution](#5-reciprocity-and-upstream-contribution)
- [6. Hosted services and remote interaction](#6-hosted-services-and-remote-interaction)
- [7. Organisations, contractors and successors](#7-organisations-contractors-and-successors)
- [8. Third-party materials and independent works](#8-third-party-materials-and-independent-works)
- [9. Contributor rights and commercial permissions](#9-contributor-rights-and-commercial-permissions)
- [10. Patent rights](#10-patent-rights)
- [11. Security, privacy and lawful disclosure](#11-security-privacy-and-lawful-disclosure)
- [12. Attribution, trademarks and recipient rights](#12-attribution-trademarks-and-recipient-rights)
- [13. Compliance, termination and remedies](#13-compliance-termination-and-remedies)
- [14. Warranty, liability and product safety](#14-warranty-liability-and-product-safety)
- [15. Governing law and interpretation](#15-governing-law-and-interpretation)
- [16. Adoption and versioning](#16-adoption-and-versioning)

---

## 0. Purpose

IGPL is intended to permit personal, educational, research, government and commercial use of technology, preserve access to its editable source, require covered improvements to be offered back to the originating project, and prohibit unauthorised resale and monetised redistribution of covered software, design materials and other covered material.

The licence applies a reciprocal framework to covered software, firmware, electronic and mechanical designs, documentation, prototypes and manufacturing information. It permits genuine paid services and physical products, while requiring reciprocity for covered modifications that are conveyed or made available through an external hosted service.

The operative sections below control over this statement of purpose.

## 1. Definitions

**1.1. License.** The Indian General Public License, version 1.0-draft.5, as set out in this document.

**1.2. Licensor.** A person or legal entity that owns or controls relevant rights and expressly grants those rights in identified material under this License.

**1.3. You.** The person or legal entity exercising rights under this License. An organisation acts through its authorised personnel, agents and representatives.

**1.4. Covered Work.** Material expressly licensed under this License and modifications or derivatives of that material to the extent governed by the Licensor's rights and applicable law.

**1.5. Covered Software.** Software or firmware within a Covered Work, including source, binaries, APKs, packages, container images, updates, ports and repackaged covered derivatives.

**1.6. Covered Design Materials.** Covered electronic or mechanical designs, engineering documentation, manufacturing information and their editable or rendered forms and covered derivatives.

**1.7. Technology Stack.** The connected covered software, firmware, electronic designs, mechanical designs, interface specifications, prototype files, test materials and manufacturing documentation implementing a product or system. This definition does not independently extend coverage to unrelated works.

**1.8. Preferred Source.** The editable form ordinarily used to modify the Covered Work, including applicable human-readable code, native CAD files, schematics, PCB layouts, HDL/FPGA source, editable diagrams, parametric models, bills of materials, fabrication files, assembly instructions and test procedures.

**1.9. Corresponding Source.** Preferred Source and the covered build, installation, assembly, configuration, test and manufacturing materials reasonably needed to reproduce and modify the relevant version. It excludes automatically regenerable artefacts, independent general-purpose tools and independent Third-Party Material that You have no legal right to supply under this License, subject to Sections 4 and 8.

**1.10. Modification.** A change, adaptation, port, redesign, translation or improvement of a Covered Work, to the extent that the resulting material is a covered derivative under applicable law. Mere compatibility or Independent Implementation is not sufficient. Material that is generated, translated, ported or reimplemented by a machine-learning or other automated system as a substitute for or implementation of the Covered Work or a substantial part of it, where You or anyone acting for You supplied Preferred Source of the Covered Work to that system as an input (including as a prompt, retrieval context, reference or fine-tuning data), is also a Modification whether or not it reproduces literal code, unless it is an Independent Implementation. Training or fine-tuning a model on Covered Material is not by itself a Modification, and this License takes no position on whether the resulting weights are a derivative under applicable law, but output of such a model that falls within the preceding sentence is a Modification.

**1.11. Convey.** To distribute, transfer, publish, supply, sell or otherwise make a copy or physical implementation of a Covered Work available to another legal person, subject to the limited internal-agency arrangement in Section 7. Remote interaction without transfer of a copy is separately addressed in Section 6.

**1.12. External Hosted Service.** A service in which a Covered Work performs a substantive operational function in providing a service to a person outside Your legal entity, directly or through a network, API, application, remote interface, proxy, white-label service, managed service or comparable arrangement. It includes paid and free services, whether access is public, restricted to customers or supplied to business partners. Covered production web hosting, reverse-proxy and inference functionality are included even when the covered runtime is behind an independently written interface or another operator. Ordinary internal development, build, administrative or analytical use, or publication of independently created outputs without ongoing provision of a service through the Covered Work, is not by itself an External Hosted Service.

**1.13. Upstream Project.** The original project, or a successor contribution channel or archive designated by the Licensor or Licensing Steward of the original Covered Work in its licensing notice. A designation applies to triggering events occurring after it is published in that notice and announced through the project's primary public channel, and does not affect a submission already made in compliance with an earlier designation. A downstream distributor, including the maintainer of a fork, may not designate itself or a repository it controls as the Upstream Project for Modifications of that Covered Work, whether or not its purpose is to evade obligations.

**1.14. Upstream Contribution.** Submission of the applicable Modification and Corresponding Source with sufficient information for review, reproduction and integration, under this License.

**1.15. Third-Party Material.** Independent material not owned or controlled by the applicable Licensor and not expressly available under this License.

**1.16. Paid Redistribution.** Conveying Covered Material in exchange for direct or indirect consideration, or monetising its distribution or covered functionality in a redistributed copy or build as described in Section 3. Genuine Services and Genuine Physical Products meeting Section 3 are excluded.

**1.17. Affiliate.** An entity controlling, controlled by, or under common control with another entity. Control means the ability to direct management or policies, through ownership, agreement or otherwise. Affiliates remain separate legal persons.

**1.18. Licensing Steward.** The person or entity identified by the applicable project licensing notice to administer permissions and contributions, only to the extent authorised by the relevant rights holders.

**1.19. Covered Material.** Any part of a Covered Work, in any form, including Covered Software, Covered Design Materials, user and engineering documentation, artwork and other media assets, fonts, translations, datasets, model weights and other trained parameters, test suites, interface specifications and prototype files.

**1.20. Independent Implementation.** An implementation of functionality, an interface or a design created by persons and systems that neither had access to nor were given as an input the Preferred Source of the Covered Work, working from public specifications, documentation or observed external behaviour, as shown by reasonably contemporaneous records (for example clean-room procedures) kept for the period in Section 4.5. Where You or those acting for You had access to the Preferred Source, You bear the burden of showing that material is an Independent Implementation.

**1.21. Recognised Coordinator.** A national or sectoral computer emergency response team (such as CERT-In), a CVE Numbering Authority or another vulnerability-coordination body that is independent of You and Your Affiliates, is not paid by You on terms that depend on its conclusions, and is able to confirm in writing the existence and seriousness of a risk and the need for delay.

**1.22. Public Archive.** A publicly readable repository or archive that requires no payment, account, non-disclosure agreement or purchase to access, and that preserves each covered version separately and identifiably.

**1.23. Genuine Service.** Has the meaning given in Section 3.4.

**1.24. Genuine Physical Product.** Has the meaning given in Section 3.5.

**1.25. Modified Deployment.** Has the meaning given in Section 6.1.

## 2. Grant and acceptance

### 2.1. Rights granted

Subject to compliance with this License, each Licensor grants You a worldwide, royalty-free, non-exclusive licence, for the duration of the relevant rights unless terminated under Section 13, to:

1. Use, study, evaluate, run and reproduce the Covered Work.
2. Modify, adapt, translate, compile, test, assemble and manufacture covered implementations.
3. Convey originals and covered derivatives without charge, subject to this License.
4. Use the Covered Work commercially, operate services, and manufacture and sell Genuine Physical Products as permitted by Section 3.
5. Make Covered Works available through External Hosted Services, subject to Sections 4–6.

### 2.2. Scope of permission

The grant extends only to rights the Licensor can lawfully grant. No unrelated intellectual-property rights or rights in independent outputs, user data, trademarks or third-party assets are implied.

### 2.3. Acceptance, written grant and mandatory law

Exercising rights that require the Licensor's permission is conditional on compliance with the applicable terms. The rights-holder adoption notice must identify the covered work, rights granted, duration, worldwide territorial scope, royalty-free basis and applicable version. To the extent legally permissible, the grant is intended to remain effective for its stated duration notwithstanding non-exercise of a granted right during any particular period. Where applicable law requires a written grant, acceptance, signatures or other formalities, the parties must satisfy them. Nothing restricts statutory exceptions, exhausted rights or other rights that cannot lawfully be restricted.

## 3. Fair redistribution and commercial use

### 3.1. Free copies and source

Original and modified Covered Material may be conveyed at no charge. Access to the covered copies, corresponding updates, Corresponding Source and the licence rights granted here must not be conditional on payment.

### 3.2. Prohibition on Paid Redistribution

Without separate written permission under Section 9, You must not engage in Paid Redistribution, including charging for APKs, binaries, source, design files, documentation, media assets, datasets, model weights, downloads, updates, access keys or activation. This applies to renamed, repackaged, white-labelled and modified covered copies and distribution through an intermediary.

### 3.3. Indirect monetisation and anti-circumvention

You must not disguise a charge for covered copies or covered licence rights as a mandatory donation, membership, subscription, purchase of credits, paid account, activation charge, bundled purchase, token transaction, referral payment, compulsory advertising gate or required provision of personal data for commercial exploitation unrelated to delivering the copy. Ordinary network and device costs paid independently of the distributor and necessary security checks do not constitute Paid Redistribution merely because they accompany receipt of a free copy. A distributor must not condition receipt of the covered copy on an unnecessary monetised transaction.

Adding to a redistributed covered copy or build any means by which You, an Affiliate or anyone You arrange receives consideration from recipients or from their use of it requires separate permission. This includes advertising, paid feature unlocks, in-app purchases, sponsored or revenue-sharing defaults (such as default search or sponsored links), the insertion or rewriting of affiliate or referral links, bundled third-party offers or monetising software development kits, and the collection, sharing or sale of recipients' data for consideration, whether that collection is required, opt-in or opt-out. Operational telemetry that is not sold, shared or otherwise exploited for consideration, and voluntary donations that do not affect access, functionality, updates or rights, are permitted.

You must not arrange through an Affiliate, agent, reseller, subcontractor, marketplace or other intermediary a transaction that would be prohibited if performed directly by You. The substance of the transaction, not its label, determines whether it is Paid Redistribution. This does not prohibit independent advertising on a Genuine Service or ordinary revenue earned using Covered Works.

### 3.4. Permitted commercial services

You may charge for actual hosting, AI inference, compute resources, training, support, installation, maintenance, custom development and warranties, in each case as a Genuine Service. These charges must not be disguised payments for covered copies or licence rights. Where copies are conveyed, they must be supplied at no charge; where a Modified Deployment is used to operate an External Hosted Service, Sections 4–6 apply.

A **Genuine Service** is a service that charges for work, resources, access or assurances actually provided to the customer and that meets all of the following:

1. Free path: the covered copies the service uses or installs, and their updates, remain available to the customer at no charge, with at least the same prominence as any paid offer, so that the service is not the only practical way to obtain a working copy.
2. Copy-neutral price: the charge is reasonably related to the work, resources or assurances provided and is the same whether the provider or the customer supplies the covered copy.
3. No gating: covered copies, updates (including security fixes) and Corresponding Source are not withheld, delayed or degraded for those who decline the service. A paid maintenance service may apply updates for the customer but may not be the only way updated copies are made available.
4. Substance: the service is not a means of delivering a covered copy that would be Paid Redistribution if charged for directly.

A Genuine Service may charge for its service access. It need not provide free compute resources, hosting, customer accounts or access to independently owned service data. It must nevertheless make the required Corresponding Source available without charge and without requiring purchase of the service.

### 3.5. Genuine physical products

You may manufacture and sell or lease Genuine Physical Products, including products containing integral covered firmware or software. Charges may reflect hardware, materials, manufacturing, assembly and Genuine Services, but may not be a separate charge for covered software, design or other Covered Material copies.

A **Genuine Physical Product** is a tangible product that meets both of the following:

1. Independent function: it has a primary function and value apart from carrying, unlocking or delivering Covered Material. A blank or generic storage medium, memory card, USB stick, NFC tag, QR card, activation token or similar carrier is not a Genuine Physical Product merely because Covered Material is loaded on it.
2. Price basis: its price reflects hardware, materials, manufacturing, assembly and Genuine Services, carries no separate or itemised charge for Covered Material, and, where the same or a materially equivalent product is offered without the Covered Material, exceeds that product's price by no more than the documented cost of loading and supporting the Covered Material.

Printed manuals, packaging and similar materials that accompany a Genuine Physical Product are part of it. A device, storage medium, token or bundle used primarily to evade the restrictions is not a permitted physical-product transaction, and a product that fails either test above is presumed to be one unless You show otherwise. Covered Corresponding Source and applicable upstream contributions remain mandatory upon conveyance.

### 3.6. No extra restrictions on recipients

You may not use an EULA, NDA, DRM, platform requirement, contract or other mechanism to prevent recipients from exercising the rights granted in covered copies, except to the limited extent expressly permitted by Sections 4.3, 7 and 11. Where a distribution platform prevents compliance, use a lawful compliant distribution method or obtain separate written permission.

## 4. Corresponding Source and reproducibility

### 4.1. Disclosure events and access

When You Convey a Covered Work, or operate a Modified Deployment as an External Hosted Service under Section 6, provide the complete version-specific Corresponding Source under this License, without charge and in a practical, accessible manner.

For a conveyed work, accompany it with the source or a prominent direct link to the source. For a Modified Deployment, provide the public source location required by Section 6. Source must correspond to the actual supplied or deployed version, not merely to an earlier upstream version.

### 4.2. Editable materials and build information

Provide applicable editable code and design files, dependency versions, build and deployment scripts, configuration templates, installation instructions, relevant interface specifications, bills of materials, fabrication and assembly instructions, and test procedures needed to reproduce and modify the covered version.

A screenshot, flattened PDF, rendered design, obfuscated substitute or binary-only export is not sufficient where editable source is required. Do not withhold covered modifications by placing them in a nominally separate module or repository.

### 4.3. Installation and technical barriers

Where You convey a physical product or software package, provide the information under Your control reasonably necessary to build and install a modified covered version on that product or a suitable equivalent environment. Do not impose an avoidable technical restriction solely to defeat the recipient's rights.

This does not require disclosure of production signing private keys, credentials, personal data, or bypassing legally required safety or security controls. Where practical, document a secure alternative such as user-controlled signing, authorised development mode or equivalent test environment. No duty to provide warranty or paid support for modified versions is implied.

### 4.4. Excluded dependencies and sensitive information

Identify independent excluded dependencies, their versions, licences, lawful acquisition methods where available, and the build or manufacturing steps and interfaces required to use them, to the extent lawfully disclosable.

Do not disclose secrets, unrelated confidential information, personal data or material that cannot lawfully be disclosed. Use safe configuration templates and synthetic test data where appropriate. Neither confidentiality labels nor missing permissions excuse withholding covered modifications. If compliance cannot be achieved lawfully, cease the triggering activity or obtain appropriate permission.

### 4.5. Retention and version identification

Maintain source access for as long as You convey or operate the relevant version and for at least three years following Your last such activity, or satisfy this requirement by providing a complete source copy with each conveyed version and ensuring an equivalent durable Public Archive for externally hosted versions. Keep version identifiers and source links accurate. Section 11 governs temporary security-sensitive exceptions.

## 5. Reciprocity and upstream contribution

### 5.1. Same-licence reciprocity

When You Convey a Modification or operate it through an External Hosted Service, license the covered derivative as a whole under this License, to the extent it constitutes a derivative under applicable law, and provide its Corresponding Source under Section 4. This does not automatically relicense independent works or mere aggregations.

### 5.2. Mandatory upstream submission

Submit covered modifications and Corresponding Source to the designated Upstream Project no later than 30 calendar days after the first conveyance or external service deployment of each modified version. Source availability under Sections 4 and 6 is required at the time of the triggering activity; the submission period is not a source-disclosure grace period.

Provide a change summary, affected version, editable changes, build or manufacturing instructions and relevant tests reasonably needed to reproduce and review the improvement. A pull request, patch or other designated contribution format is acceptable, but a submission must be reviewable: changes are divided into logical, individually buildable units with explanatory messages (and history, where it exists), in Preferred Source form, and are not minified, obfuscated or machine-generated unless that is the Preferred Source. A single monolithic submission combining unrelated changes, or one that the Upstream Project cannot reasonably review, is not a complete submission unless the changes are inseparable. Submit all covered modifications in every distributed or deployed version; there is no exception solely because an individual change is small. A consolidated submission may cover multiple versions if it identifies every affected version, contains all corresponding changes and meets the deadline for the earliest included version. A previously complete submission need not be duplicated for an unchanged version. This applies across the covered Technology Stack.

### 5.3. Acceptance is not required

The Upstream Project need not accept, merge, endorse or maintain contributions. The duty is to make a complete good-faith submission, not to obtain approval. Rejection does not prevent compliant independent forks.

### 5.4. Unavailable or inactive upstream

If upstream is abandoned or unavailable, a documented reasonable submission attempt followed by publication in a Public Archive under this License within the Section 5.2 deadline satisfies the submission duty.

If upstream rejects a submission or fails to respond within 60 days, publish or maintain the submitted materials in a Public Archive and document the submission outcome. Do not delay the independent source-availability duty while awaiting a response. Section 11 governs responsible disclosure.

Publication in a Public Archive under this Section is complete only when a notice linking to it has been delivered to the Upstream Project's designated contribution channel or, if none is reachable, posted in the Upstream Project's last known public channel. A repository controlled by You or Your Affiliates qualifies only if it meets the definition of Public Archive, and never becomes the Upstream Project.

### 5.5. Private modifications

Modifications that remain within Your legal entity, are not conveyed and are not used to operate an External Hosted Service are exempt from Sections 4–6 until a triggering event occurs. Section 7 provides a narrow exception for agents working solely on Your behalf.

## 6. Hosted services and remote interaction

### 6.1. Network reciprocity

If You operate a Modified Deployment to provide an External Hosted Service, You must make the actual deployed version's Corresponding Source available under this License, free of charge, from the time the service becomes available, and submit covered changes upstream under Section 5.

This applies whether the service is paid or free, public or private to external customers, and whether functionality is provided directly or through wrappers, APIs, proxies, hosted containers, white-label interfaces or intermediaries. It includes a covered backend performing substantive hosting or computation for external users, even if those users never directly interact with its interface. Neither the absence of an APK transfer, the use of an independent frontend, nor describing the arrangement as hosting excuses these obligations. Each party exercising covered rights must ensure compliance with its applicable source and submission obligations; a shared compliant source archive and upstream submission may fulfil overlapping duties for the same version.

A **Modified Deployment** is any deployment of a Covered Work other than an unmodified copy of an identified upstream version configured only through configuration options that the Covered Work itself provides and documents. It includes a deployment whose behaviour, as experienced by external users or by systems that interact with the service, is changed by patching, binary or bytecode rewriting, instrumentation, hooking or code injection, or by wrappers, proxies or sidecars that alter the content or behaviour of the Covered Work's processing, whether or not any covered source file has been edited. Routing, encrypting, authenticating, rate-limiting or logging traffic is not by itself a Modified Deployment, and neither is use of an extension mechanism that the Covered Work documents, for its documented purpose, although material that uses such a mechanism may itself be a Modification.

### 6.2. Source access for service users

Provide a clear, reasonably discoverable source link to external users, such as in the interface, documentation or API metadata, and maintain the Corresponding Source in a publicly accessible archive without a paid account, restrictive NDA or requirement to purchase the service.

If the deployment is not a Modified Deployment, identify its version and upstream source where the service offers the Covered Work's substantive functionality. No new upstream contribution is required for an unmodified deployment, and it may be offered as a paid Genuine Service, but the identification must remain reasonably discoverable and must not be removed or obscured.

### 6.3. Boundaries

These obligations apply only to covered modifications and materials needed to reproduce the covered portion. They do not require disclosure of customer prompts, private datasets, independent models, independent services, credentials, or unrelated business software merely because they interact with the Covered Work.

They do not require free service access, disclosure of all infrastructure, or publication of independently created outputs unless those outputs themselves contain covered material subject to this License.

## 7. Organisations, contractors and successors

### 7.1. Separate legal entities

Transfers to Affiliates, subsidiaries, franchisees, joint ventures, resellers and external contractors constitute conveyance where they receive covered copies, except for the narrowly defined agency arrangement below. An external service provided to an Affiliate is subject to Section 6 on the same basis as any other external service.

Employee use solely on behalf of the same legal entity is internal use.

### 7.2. Limited internal-agency arrangement

You may provide covered copies to an agent or contractor solely to modify, test or operate them on Your behalf and under Your direction, without treating that arrangement alone as a disclosure trigger, provided applicable law permits this treatment and the written arrangement:

1. Limits the copies and modifications to work exclusively on Your behalf.
2. Prohibits independent use, reuse for other customers and onward distribution outside that arrangement.
3. Requires return or deletion of working copies when the engagement ends, subject to lawful retention and compliance records.
4. Ensures You obtain sufficient rights in the resulting modifications to fulfil this License if a disclosure event occurs.

You remain responsible for compliance within the arrangement, and must ensure that agents exercising covered rights act within its scope. A principal may not claim internal use when its agent operates a Modified Deployment to provide an External Hosted Service on the principal's behalf. In that situation, Sections 4–6 apply to the external operation; a single complete source disclosure and upstream submission may satisfy overlapping duties for the same version. This exception does not exempt external customer services or delivery of copies for independent use, and cannot be used to shift a commercial distribution operation to an agent.

### 7.3. Corporate restructuring and transfers

A share acquisition alone does not require disclosure if no covered copies are conveyed and no new external service is operated. An asset transfer, merger, outsourcing or change in operational entity involving conveyance or external operation triggers the applicable obligations unless the narrow agency exception applies.

A successor exercising rights under this License must comply with its terms. Transfer or restructuring does not extinguish accrued obligations or recipients' existing rights. This License does not itself impose liability on unrelated persons who have not assumed or exercised covered rights.

## 8. Third-party materials and independent works

Before conveying or externally deploying a combined work, identify material third-party components and applicable licences, preserve required notices, and ensure all terms are compatible for the specific combination.

No provision automatically relicenses independent dependencies, model weights, tools, mere aggregations or independently created works. If independent Third-Party Material cannot be supplied under this License, follow Section 4.4. This exclusion does not excuse missing covered source or authorise an otherwise prohibited combination.

If terms conflict, obtain permission, replace or lawfully separate the incompatible component, or refrain from the conflicting activity. Documentation alone is not a permission.

## 9. Contributor rights and commercial permissions

### 9.1. Inbound rights and provenance

Contributors retain ownership of their contributions unless they separately assign rights in a valid written agreement. By making an Upstream Contribution, they must grant the rights necessary for its use, modification, reproduction and distribution under this License, including the patent licence in Section 10, and confirm that they have authority to do so.

A contributor acting for an employer or another owner must obtain the relevant authorisation. Identify third-party material and preserve applicable notices. Do not submit material that You cannot lawfully contribute.

### 9.2. Separate commercial licences

Only the applicable rights holders or their expressly authorised Licensing Steward may grant written permission for otherwise prohibited activities, including Paid Redistribution, under separately agreed conditions. Permission from one rights holder does not override another's rights.

A separate commercial agreement must identify the material, authorised rights, parties, territory, duration and agreed consideration or royalty terms as applicable. It must satisfy the formalities required by governing law. An ordinary upstream submission does not automatically authorise proprietary relicensing.

### 9.3. Contributor licensing agreements

A project may require an affirmative, separately documented contributor licence agreement before accepting changes into a commercially licensable upstream branch. Such an agreement may grant the designated steward non-exclusive rights to offer that contribution under other licences, including paid licences, and may authorise the steward to enforce this License in respect of that contribution under Section 13.4, while leaving the contributor's ownership intact.

The agreement must identify the contribution and rights granted, territory, duration, consideration and other applicable terms, and be accepted by the rights holder or authorised representative. A commit, fork or silence does not by itself establish this additional permission.

The project must not represent that it can commercially relicense contributions for which it lacks the required grant. Declining a separate agreement does not excuse Section 5 submission, and does not prevent compliance through the rejection or archive mechanism. Existing contributions cannot be retroactively relicensed without authority.

### 9.4. Steward accountability

A Licensor that designates a Licensing Steward must ensure that the steward maintains a record of rights-holder grants and permissions, and may only delegate licensing authority within the scope of those grants. No separate fee is required for activities already permitted by this License.

### 9.5. Fair dealing in commercial permissions

A Licensor that designates a Licensing Steward must ensure that, when the steward grants permission under Section 9.2, the steward publishes the standard terms on which such permission is available, does not grant exclusive permission, does not grant permission on terms more favourable to itself, its Affiliates or related persons than to unrelated applicants for the same use, and publishes at least annually a summary of the permissions granted and the use made of any consideration received. A licensing notice may impose stricter terms.

## 10. Patent rights

Each Licensor grants a worldwide, royalty-free, non-exclusive patent licence under claims it owns or controls that are necessarily infringed by making, using, importing, selling or conveying its Covered Work or covered derivatives, only for activities permitted by this License. A person who Conveys, deploys through an External Hosted Service or submits upstream a Modification is a Licensor of that Modification for this Section 10 and grants this licence under claims it owns or controls that are necessarily infringed by the Modification alone or combined with the Covered Work it modifies.

If You initiate patent litigation alleging that a Covered Work or an incorporated contribution infringes a patent, the relevant patent grant may terminate to the extent permitted by law. No patent licence is granted for unrelated implementations, claims controlled by third parties or prohibited Paid Redistribution.

You must not knowingly impose a discriminatory patent arrangement that prevents recipients from exercising rights granted in covered copies. If an unavoidable patent obligation conflicts with this License, obtain permission or cease the conflicting activity.

## 11. Security, privacy and lawful disclosure

### 11.1. Coordinated disclosure exception

Where immediate public release of a Modification would create a credible security or safety risk arising from a specific, identified and unremediated vulnerability or hazard, You may temporarily defer the affected portions, and only those portions, of public source disclosure and upstream submission. Disclose unaffected materials normally. A wish to keep changes confidential, a commercial or competitive interest, or a risk not tied to an identified vulnerability or hazard does not qualify.

The deferral does not limit the Corresponding Source that recipients of a conveyed copy are entitled to under Section 4 for the version they receive, except that during the deferral You may require those recipients to keep the deferred portions confidential, provided this does not restrict their rights to use, modify and run that version. If even confidential disclosure to recipients would create the risk, do not convey the affected version until it no longer would.

Notify upstream through a safe private channel before relying on this Section or, if that is not possible, as soon as reasonably practicable. If none exists, document reasonable attempts without exposing the vulnerability and engage a Recognised Coordinator.

### 11.2. Time limits and safeguards

Keep a written record (a Deferral Record) of the justification, the identified vulnerability or hazard (described to the extent safe), the affected version and portions, the remediation plan, and the date and manner of notice under Section 11.1, and provide it on request to the Upstream Project and to any Recognised Coordinator involved. The deferral ends when the risk is mitigated or 90 calendar days after the first event that would otherwise require public disclosure of the affected material, whichever occurs first. If You knew of the issue earlier, notify upstream privately at once. A new build, transfer, deployment or change of operator does not restart this clock for the same undisclosed issue, and a separately identified vulnerability or hazard needs its own Deferral Record and cannot be used to continue an existing deferral. The deferral may be extended beyond 90 days only if a Recognised Coordinator confirms in writing that disclosure at that time would still create a credible risk of serious harm, in increments of up to 30 calendar days each needing fresh written confirmation, and in no case beyond 180 calendar days after the first event that would otherwise require public disclosure. If an extension cannot be justified, cease the triggering activity or disclose as required, subject to applicable law. Indefinite commercial secrecy is not permitted.

Once the exception ends, make the deferred Corresponding Source available without undue delay and submit the deferred materials upstream as soon as reasonably practicable. Both obligations must be fulfilled no later than 30 calendar days after the end of the exception; this outer deadline does not create an automatic additional period of secrecy. Where disclosure is prohibited by law, follow Section 4.4; cease the triggering activity if lawful compliance is impossible.

### 11.3. Privacy and confidential material

Nothing requires unlawful disclosure of personal data, classified information, export-controlled material or third-party secrets. Redact only what the law, or the pre-existing rights of an independent third party, actually require; describe each redaction by category and legal or contractual basis in the Corresponding Source documentation, without disclosing the protected content; provide safe substitutes where possible; and do not use confidentiality to evade covered-source obligations. Third-party secrets means material that You received from an independent third party independently of the Covered Work. Modifications to the Covered Work made by or for You are never third-party secrets, even where made for a customer under a confidentiality agreement. Do not publish credentials or operational private keys.

## 12. Attribution, trademarks and recipient rights

Preserve appropriate copyright, patent, attribution and licence notices. Include this License with covered copies, identify material changes and the version and date of those changes, and conspicuously label unofficial modified builds and products.

Provide a reasonably discoverable notice or source link in the interface, package documentation or product materials, as appropriate. Do not imply official endorsement or use protected names, logos, trademarks or certification marks without permission, except for accurate attribution or other lawful use.

Recipients obtain the applicable licence rights directly from the relevant Licensors. No distribution agreement may remove those rights. Lawfully obtained rights under an independent third-party licence remain unaffected.

## 13. Compliance, termination and remedies

### 13.1. Compliance records

Persons and organisations engaging in conveyance, external operation or commercial distribution must retain reasonably sufficient version, source, submission and relevant permission records for the applicable Section 4.5 period. On a specific, reasonable written compliance request from a relevant rights holder, provide evidence necessary to demonstrate compliance within 30 days, subject to lawful confidentiality and privacy safeguards.

Where You claim confidentiality over any of the evidence, offer to give it to an independent technical expert who is bound by confidentiality and acceptable to the requesting rights holder (acting reasonably), who may report whether the version concerned complies. Failure to respond within 30 days to a request that meets this Section, or to provide the evidence or expert access described in it, is a material violation and raises a rebuttable presumption, as between You and the requesting rights holder, that the version concerned was conveyed or deployed without compliant Corresponding Source.

This is not an unrestricted audit right, a right to obtain customer data or a duty to expose unrelated business records. Additional audit access requires separate agreement or lawful process.

### 13.2. Termination and cure

Material violation terminates the relevant granted permissions to the extent permitted by law. On discovering a violation or receiving a reasonably specific notice, promptly stop the non-compliant activity and remedy it, including making required source and contributions available and, where the violation involved Paid Redistribution or other consideration received in breach of Section 3, offering each affected recipient who paid a refund of what they paid and giving the affected rights holders, on request, a written account of the consideration received.

For a first material violation, permissions may be reinstated upon full cure, meaning completion of every step in the preceding paragraph, within 30 days of awareness or notice, whichever is earlier, to the extent the relevant rights holder has not lawfully provided otherwise. Repeated or deliberate violations require express reinstatement by the affected rights holder. A violation is deliberate if You knew the activity was non-compliant when it began or continued it after notice. The steps required for cure are conditions of reinstatement and are not penalties or damages. A cure does not waive accrued claims unless agreed.

### 13.3. Remedies and downstream rights

Relevant rights holders may seek remedies available under applicable law, including injunctions, damages and other lawful relief. No automatic penalty, ownership transfer, retroactive commercial fee or guaranteed remedy is created by this clause.

Termination does not extinguish the rights of compliant downstream recipients. Accrued obligations, source-retention duties to the extent enforceable, disclaimers and dispute provisions survive termination as applicable.

### 13.4. Enforcement authority

Each rights holder may enforce this License as to its own rights. A rights holder may, in a licensing notice, contributor licence agreement or other signed writing, authorise the Licensing Steward or another representative to enforce this License on its behalf, including by giving notice of violations, accepting cure and bringing proceedings in the rights holder's name or jointly with others. Without that written authorisation a Licensing Steward has no authority to enforce this License or to accept cure on behalf of any rights holder other than itself.

## 14. Warranty, liability and product safety

**TO THE MAXIMUM EXTENT PERMITTED BY APPLICABLE LAW, THE COVERED WORK IS PROVIDED AS IS, WITHOUT EXPRESS OR IMPLIED WARRANTIES OR CONDITIONS, INCLUDING MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE, ACCURACY, SAFETY OR NON-INFRINGEMENT.**

**TO THE MAXIMUM EXTENT PERMITTED BY APPLICABLE LAW, NO LICENSOR OR CONTRIBUTOR IS LIABLE FOR DAMAGES OR OTHER LIABILITY ARISING FROM THE USE, MODIFICATION, MANUFACTURE, DISTRIBUTION OR DEPLOYMENT OF THE COVERED WORK, EXCEPT WHERE LIABILITY CANNOT LAWFULLY BE EXCLUDED OR HAS BEEN SEPARATELY ASSUMED.**

Manufacturers, integrators and operators remain responsible for applicable product safety, electrical, environmental, consumer protection, privacy and other legal requirements. This License is not a safety certification or warranty of suitability.

## 15. Governing law and interpretation

### 15.1. Governing law and forum

The proposed governing law is the law of India, without displacing mandatory applicable protections or intellectual-property rules in other jurisdictions. Disputes may be brought in courts of competent jurisdiction in India; a court in Kolkata, West Bengal, is preferred only where it independently has jurisdiction and the choice is lawful. Nothing prevents seeking urgent relief or enforcing rights in another competent forum where permitted.

The parties should attempt good-faith resolution when practical, but no negotiation period prevents urgent relief or compliance with statutory limitation periods. No mandatory arbitration is imposed.

### 15.2. Severability and construction

If a provision is held unenforceable, the remaining provisions continue to the extent permitted by law. A competent authority may limit the invalid provision only to the extent lawfully permitted. If a restriction central to the grant cannot be lawfully applied, severability does not automatically create a broader grant; seek a lawful determination or separate permission.

Headings are for navigation. Express exceptions control only within their stated scope. No failure to enforce a right constitutes permanent waiver. This License does not restrict statutory rights that cannot lawfully be waived.

### 15.3. Relationship to other licences

IGPL is a standalone source-available proposal and its Paid Redistribution restrictions are inconsistent with the OSI Open Source Definition. It is not GNU GPL, AGPL, CERN OHL or a Creative Commons licence. Compatibility must be assessed for each combination and version. No government, institutional or standards-body approval is claimed.

## 16. Adoption and versioning

### 16.1. Rights-holder adoption checklist

Before adopting any final IGPL text:

1. Obtain qualified legal review of the complete text, scope, jurisdiction, disclosure conditions, formalities, enforceability and compatibility.
2. Identify the covered material, rights holders, adopted version, designated upstream and commercial-permission contact in a clear written licensing notice.
3. Obtain all required rights-holder consents, including employer permissions where relevant.
4. Maintain a third-party licence and dependency inventory and publish the required reproducible source.
5. Establish private vulnerability reporting and contribution channels.
6. If offering separate commercial licences, maintain affirmative written contributor permissions under Section 9.
7. Provide the applicable licence with distributions and an accessible source location.
8. Do not distribute production releases under a draft text. Where material was distributed under an earlier draft, issue later releases under the latest reviewed text.

### 16.2. Version-specific grant

A grant under a specified version does not automatically extend to later versions. A revised draft or future final text does not retroactively change existing valid grants or contributors' rights. Relicensing requires the relevant authority. A text labelled as a draft is a discussion text and not a production licence, and a recipient who obtains a later release takes it under the text identified for that release.

### 16.3. Discussion-only notice

For projects considering this draft, use the following notice until a legally reviewed text is expressly adopted:

> This project is exploring the Indian General Public License (IGPL) 1.0, version 1.0-draft.5, an experimental source-available licensing proposal. Publication of this discussion draft is not a final production licence grant. Consult qualified counsel and obtain all necessary rights-holder permissions before adoption or production distribution.

---

*End of IGPL 1.0 — Draft 5.*
