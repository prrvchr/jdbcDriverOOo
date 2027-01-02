<!--
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-27 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
-->
# [![jdbcDriverOOo logo][1]][2] Documentation

**This [document][3] in English.**

**L'utilisation de ce logiciel vous soumet à nos [Conditions d'utilisation][4]**

# version [1.7.1][5]

**Cette nouvelle version ne permettra pas de se connecter avec des fichiers .odb créés avec une version antérieure sans redéfinir la source de données.**  
Veuillez consulter [Ce qui a été fait pour la version 1.7.0][6] pour connaître la procédure à suivre.

## Introduction:

**jdbcDriverOOo** fait partie d'une [Suite][7] d'extensions [LibreOffice][8] ~~et/ou [OpenOffice][9]~~ permettant de vous offrir des services inovants dans ces suites bureautique.  

Cette extension est la transcription en Java pur de l'API [java.sql.*][10] vers l'API SDBC de UNO (ie: [com.sun.star.sdbc][11], [com.sun.star.sdbcx][12] et [com.sun.star.sdb][13]).
**Elle vous permet d'utiliser le pilote JDBC de votre choix directement dans Base.**

Elle embarque les pilotes pour les base de données suivantes:
- [HyperSQL ou HsqlDB][14] version 2.7.4
- [SQLite via xerial sqlite-jdbc][15] version 3.51.1.1-SNAPSHOT
- [MariaDB via Connector/J][16] version 3.5.10
- [PostgreSQL via pgJDBC][17] version 42.7.13
- [H2 Database Engine][18] version 2.5.250
- [Apache Derby][19] version 11.16.1.1
- Firebird via [Jaybird][20] version 6.0.7 et [JaybirdEmbedded][21] version 1.0.0
- [MySQL via Connector/J][22] version 26.7.0
- Oracle Database 26ai (23.26.3.0) JDBC Driver via [ojdbc17.jar][23].
- Microsoft SQL Server via [mssql-jdbc-13.4.0.jre11.jar][24].
- Microsoft Access via [ucanaccess-5.1.4.jar][25].
- [Pilote juda][26] version 484-SNAPSHOT une version amélioré du pilote [Trino][27].  
  Pour plus d'informations sur l'utilisation du pilote juda, veuillez consulter la section [LibreOffice Base avec Trino][28].

Grâce aux pilotes fournissant un moteur de base de données intégré tels que: HsqlDB, H2, SQLite, Derby, UCanAccess ou Jaybird, il est possible dans Base de créer et gérer très facilement des bases de données, aussi facilement que de créer des documents Writer.  
Vous trouverez les informations nécessaires à la création d'une base de données avec ces pilotes dans la section: [URL de connexion][30]

Etant un logiciel libre je vous encourage:
- A dupliquer son [code source][31].
- A apporter des modifications, des corrections, des améliorations.
- D'ouvrir un [dysfonctionnement][32] si nécessaire.
- De [participer au frais][33] de la [certification CASA][34].

Bref, à participer au developpement de cette extension.  
Car c'est ensemble que nous pouvons rendre le Logiciel Libre plus intelligent.

___

## Prérequis:

jdbcDriverOOo est un pilote JDBC écrit en Java.  
Son utilisation nécessite [l'installation et la configuration][35] dans LibreOffice d'un **JDK Java version 17 ou ultérieure**.  
Je vous recommande [Adoptium][36] comme source d'installation de Java.

**Si vous utilisez une version de LibreOffice antérieure à 25.8.x, vous devez installer manuellement l'instrumentation Java.** Pour installer l'instrumentation Java avec LibreOffice, veuillez consulter la section [Comment installer l'Instrumentation Java][37].

La version minimale de LibreOffice prise en charge par l'extension jdbcDriverOOo dépend de la façon dont vous avez installé LibreOffice sur votre ordinateur:

- **Quelle que soit la plateforme**, si vous avez installé LibreOffice depuis le [site de téléchargement de LibreOffice][38], **la version minimale de LibreOffice est 7.0**.

- **Sous Linux** si vous avez utilisé le gestionnaire de paquets pour installer LibreOffice, **la version minimale de LibreOffice est 6.0**. Cependant, vous devez vous assurer que la version de Python fournie par le système n'est pas inférieure à 3.8.  
  De plus, vous pouvez rencontrer les problèmes suivants:
  - Vous êtes sujet au [dysfonctionnement #139538][39]. Pour contourner le problème, veuillez **désinstaller les paquets** avec les commandes:
    - `sudo apt remove libreoffice-sdbc-hsqldb` pour désinstaller le paquet libreoffice-sdbc-hsqldb.
    - `sudo apt remove libhsqldb1.8.0-java` pour désinstaller le paquet libhsqldb1.8.0-java.  
  Si vous souhaitez quand même utiliser la fonctionnalité HsqlDB intégré fournie par LibreOffice, alors installez l'extension [HyperSQLOOo][40].
  - Vos packages Python fournis par le système sont obsolètes. La journalisation de l'extension vous permettera de vérifier si c'est le cas. Elle est accessible via le menu: **Outils -> Options -> LibreOffice Base -> Pilote JDBC pur Java -> Options du pilote UNO -> Voir journal -> Info système** et nécessite le redemarrage de LibreOffice aprés son activation.  
  Si des paquets obsolètes apparaissent, vous pouvez les mettre à jour avec la commande:  
  `pip install --upgrade <package-name>`  
  Pour plus d'information voir: [Ce qui a été fait pour la version 1.1.0][41].

___

## Installation:

Il semble important que le fichier n'ait pas été renommé lors de son téléchargement.  
Si nécessaire, renommez-le avant de l'installer.

- ![jdbcDriverOOo logo][42] Installer l'extension **[jdbcDriverOOo.oxt][43]** [![Version][44]][43]

Redémarrez LibreOffice après l'installation.  
**Attention, redémarrer LibreOffice peut ne pas suffire.**
- **Sous Windows** pour vous assurer que LibreOffice redémarre correctement, utilisez le Gestionnaire de tâche de Windows pour vérifier qu'aucun service LibreOffice n'est visible après l'arrêt de LibreOffice (et tuez-le si ç'est le cas).
- **Sous Linux ou macOS** vous pouvez également vous assurer que LibreOffice redémarre correctement, en le lançant depuis un terminal avec la commande `soffice` et en utilisant la combinaison de touches `Ctrl + C` si après l'arrêt de LibreOffice, le terminal n'est pas actif (pas d'invité de commande).

Après avoir redémarré LibreOffice, vous pouvez vous assurer que l'extension et son pilote sont correctement installés en vérifiant que le pilote `io.github.prrvchr.jdbcDriverOOo.Driver` est répertorié dans le **Pool de Connexions**, accessible via le menu: **Outils -> Options -> LibreOffice Base -> Connexions**. Il n'est pas nécessaire d'activer le pool de connexions.

Si le pilote n'est pas répertorié, la raison de l'échec du chargement du pilote peut être trouvée dans la journalisation de l'extension. Cette journalisation est accessible via le menu: **Outils -> Options -> LibreOffice Base -> Pilote JDBC Pure Java -> Options de journalisation**.  
La journalisation `Driver` doit d'abord être activée, puis LibreOffice redémarré pour obtenir le message d'erreur dans le journal.

**Attention ne pas oublier:**
- De mettre à jour la version du JRE ou JDK Java installée sur votre ordinateur si nécessaire, cette nouvelle version de jdbcDriverOOo nécessite **Java version 17 ou ultérieure** au lieu de Java 11 auparavant.
- D'installer l'instrumentation Java si LibreOffice est inférieur à 25.8, veuillez suivre la description dans la section [Comment installer l'instrumentation Java][37].

___

## Utilisation:

Ceci explique comment utiliser une base de données HsqlDB.  
Les protocoles pris en charge par HsqlDB sont: hsql://, hsqls://, http://, https://, mem://, file:// et res://.  
Ce mode d'utilisation vous explique comment vous connecter avec les protocoles **file://** et **hsql://**.

### Comment créer une nouvelle base de données:

Dans LibreOffice / OpenOffice aller au menu: **Fichier -> Nouveau -> Base de données**

![jdbcDriverOOo screenshot 1][45]

A l'étape: **Sélectionner une base de données**
- selectionner: Connecter une base de données existante
- choisir: **Pilote HsqlDB**
- cliquer sur le bouton: Suivant

![jdbcDriverOOo screenshot 2][46]

A l'étape: **Paramètres de connexion**

- pour le protocole: **file://**
    - dans URL de la source de données saisir:
        - pour **Linux**: `file:///tmp/testdb;shutdown=true;hsqldb.default_table_type=cached;get_column_name=false`
        - pour **Windows**: `file:///c:/tmp/testdb;shutdown=true;hsqldb.default_table_type=cached;get_column_name=false`

- pour le protocole: **hsql://**
    - Dans un terminal, se placer dans un dossier contenant l'archive hsqldb.jar et lancer:
        - pour **Linux**: `java -cp hsqldb.jar org.hsqldb.server.Server --database.0 file:///tmp/testdb --silent false`
        - pour **Windows**: `java -cp hsqldb.jar org.hsqldb.server.Server --database.0 file:///c:/tmp/testdb --silent false`
    - dans URL de la source de données saisir: `hsql://localhost/`

- cliquer sur le bouton: Suivant

![jdbcDriverOOo screenshot 3][47]

A l'étape: **Paramétrer l'authentification de l'utilisateur**
- cliquer sur le bouton: Tester la connexion

![jdbcDriverOOo screenshot 4][48]

Si la connexion a réussi, vous devriez voir cette fenêtre de dialogue:

![jdbcDriverOOo screenshot 5][49]

Maintenant à vous d'en profiter...

### Comment mettre à jour le pilote JDBC:

Si vous souhaitez mettre à jour une base de données HsqlDB intégrée (un seul fichier odb), veuillez vous référer à la section: [Comment migrer une base de données intégrée][50].

Il est possible de mettre à jour le pilote JDBC (hsqldb.jar, h2.jar, derbytools.jar) vers une version plus récente.  
Si vous utilisez HsqlDB comme base de données, procédez comme suit:
1. Faite une copie (sauvegarde) du dossier contenant votre base de données.
2. Lancer LibreOffice / OpenOffice et changez la version du pilote JDBC par le menu: **Outils -> Options -> LibreOffice Base -> Pilote JDBC pur Java -> Options des pilotes JDBC**, par une version plus récente.
3. Redémarrer LibreOffice / OpenOffice aprés le changement du pilote (hsqldb.jar, h2.jar, derbytools.jar).
4. Dans Base, aprés avoir ouvert votre base de données, allez au menu: **Outils -> SQL** et tapez la commande SQL: `SHUTDOWN COMPACT` ou `SHUTDOWN SCRIPT`.

Maintenant votre base de données est à jour.

___

## Amélioration dans LibreOffice/OpenOffice Base:

Ce pilote permet dans LibreOffice / OpenOffice Base la gestion des **utilisateurs**, des **rôles** (groupes) et de leurs **privilèges** associés de la base de données sous jacente.

### La gestion des utilisateurs et des privilèges dans Base:

La gestion des utilisateurs de la base de données sous jacente est accessible dans Base par le menu: **Administration -> Gestion des utilisateurs**

![jdbcDriverOOo screenshot 6][51]

La gestion des privilèges des utilisateurs de la base de données sous jacente est accessible dans cette fenêtre par le bouton: **Modifier les privilèges**  
Si le privilège est hérité d'un rôle assigné, la case à cocher est de type à trois états.

![jdbcDriverOOo screenshot 7][52]

### La gestion des rôles (groupes) dans Base:

La gestion des rôles (groupes) de la base de données sous jacente est accessible dans Base par le menu: **Administration -> Gestion des groupes**

![jdbcDriverOOo screenshot 8][53]

La gestion des utilisateurs membres du groupe de la base de données sous jacente est accessible dans cette fenêtre par le bouton: **Utilisateurs du groupe**

![jdbcDriverOOo screenshot 9][54]

La gestion des roles assignés au groupe de la base de données sous jacente est accessible dans cette fenêtre par le bouton: **Roles du groupe**  
Cette fonctionnalité est une extension de l'API UNO et ne sera disponible que si le pilote LibreOffice / OpenOffice sous jacent le permet.

![jdbcDriverOOo screenshot 10][55]

___

## LibreOffice Base avec Trino:

Pour vous connecter simultanement à plusieurs bases de données dans LibreOffice Base, vous devez utiliser l'extension **judaOOo**, qui utilise [juda][56] la version améliorée de [Trino][26] conçue à cet effet.  
L'extension **judaOOo** permet d'intégrer un serveur **juda** dans LibreOffice. Tout ce qui concerne la configuration du serveur **juda** est expliqué dans la documentation de l'extension [judaOOo][57].

Si le serveur juda s'exécute sur la même machine que celle où vous utilisez LibreOffice pour vous y connecter, vous devez utiliser l'URL suivante dans Base:
- `//localhost:8080`, après avoir sélectionné `juda pure Java` comme type de source de données.

Sinon, remplacez `localhost` par l'adresse IP du serveur juda.

**Une fois connecté au serveur juda via LibreOffice Base, vous pourrez visualiser tous les connecteurs définis dans l'extension judaOOo comme une seule et même base de données.**  
Un outil autrefois réservé aux géants de la technologie est désormais disponible dans LibreOffice Base.  
Je tiens à remercier @PeterSchmidt23, qui m'a fait [découvrir Trino][58] et qui, d'une certaine manière, a rendu cela possible.

___

## URL de connexion:

Certaines bases de données comme HsqlDB, H2, SQLite, Derby, UCanAccess ou Firebird via Jaybird permettent la création de la base de données lors de la connexion si cette base de données n'existe pas encore.
Cette fonctionnalité rend la création de bases de données aussi simple que celle de documents Writer. Généralement il suffit d'ajouter l'option attendue par le pilote à l'URL de connexion.
Cette URL de connexion peut être différente selon le système d'exploitation de votre ordinateur (Windows, Linux ou MacOS).  
Pour créer une base de données, dans LibreOffice allez dans le menu: **Fichier -> Nouveau -> Base de données -> Connecter une base de données existante**, puis selon votre choix:

- **HsqlDB pure Java**:
  - Linux: `file:///home/prrvchr/testdb/hsqldb/db;hsqldb.default_table_type=cached;create=true`
  - Windows: `C:\Utilisateurs\prrvc\testdb\hsqldb\db;hsqldb.default_table_type=cached;create=true`
- **H2 pure Java**:
  - Linux: `file:///home/prrvchr/testdb/h2/db`
  - Windows: `C:\Utilisateurs\prrvc\testdb\h2\db`
- **SQLite pure Java**:
  - Linux: `file:///home/prrvchr/testdb/sqlite/test.db`
  - Windows: `C:/Utilisateurs/prrvc/testdb/sqlite/test.db`
- **Derby pure Java**:
  - Linux: `/home/prrvchr/testdb/derby;create=true`
  - Windows: `C:\Utilisateurs\prrvc\testdb\derby;create=true`
- **MS Access pure Java**:
  - Linux: `///home/prrvchr/testdb/test.accdb;newDatabaseVersion=V2010`
  - Windows: `//C:/Utilisateurs/prrvc/testdb/test.accdb;newDatabaseVersion=V2010`
- **Firebird pure Java**:
  - Linux: `embedded:/home/prrvchr/testdb/firebird?createDatabaseIfNotExist=true`
  - Windows: `embedded:C:\Utilisateurs\prrvc\testdb\firebird?createDatabaseIfNotExist=true`

  Firebird utilise [JaybirdEmbedded][21] pour fonctionner en mode embarqué. Vous trouverez les plateformes prises en charge dans la documentation de [JaybirdEmbedded][21].  
  Pour les plateformes non prises en charge, vous pouvez toujours installer [Firebird Server][59] correspondant à votre plateforme.

Une fois le fichier **odb** créé et ouvert dans **LibreOffice Base**, il peut être **nécessaire, voire recommandé**, de supprimer l'option de création existante dans l'URL de connexion.  
Pour ce faire, dans **Base**, accédez au menu: **Édition > Base de données > Propriétés... > Général**. Vous devrez enregistrer le fichier et le rouvrir pour que les modifications soient prises en compte.

___

## Comment installer l'Instrumentation Java:

Afin d'utiliser les services Java SPI offerts par l'implémentation `RowSetFactory.jar`, l'instrumentation Java doit être installée sous LibreOffice.  
Cela se fait automatiquement à partir de la version 25.8.x de LibreOffice, mais doit être fait manuellement pour les versions inférieures.  
Voici les différentes étapes:
- Télécharger l'archive [InstrumentationAgent.jar][60] et placez-la dans un dossier.
- Dans LibreOffice, par le menu: **Outils -> Options -> LibreOffice -> Avancé -> Options Java -> Paramètres -> Paramètre de démarrage Java** ajouter la commande:
    - Pour Windows: `-javaagent:c:\dossier\InstrumentationAgent.jar`.
    - Pour Linux: `-javaagent:/dossier/InstrumentationAgent.jar`.

    Bien entendu, le chemin vers l'archive reste à adapter à votre cas d'utilisation.
- Redémarrez LibreOffice pour prendre en compte ces modifications.

Si vous pensez qu'il serait bon d'éviter cette manipulation, demandez à LibreOffice de [rétroporter l'instrumentation Java][61].

___

## Comment créer l'extension:

Normalement, l'extension est créée avec Eclipse pour Java et [LOEclipse][80]. Pour contourner Eclipse, j'ai modifié LOEclipse afin de permettre la création de l'extension avec Apache Ant.  
Pour créer l'extension jdbcDriverOOo avec l'aide d'Apache Ant, vous devez:
- Installer le [SDK Java][81] version 17 ou supérieure.
- Installer [Apache Ant][82] version 1.10.0 ou supérieure.
- Installer [LibreOffice et son SDK][83] version 7.x ou supérieure.
- Cloner le dépôt [jdbcDriverOOo][84] sur GitHub dans un dossier.
- Depuis ce dossier, accédez au répertoire: `source/jdbcDriverOOo/`
- Dans ce répertoire, modifiez le fichier `build.properties` afin que les propriétés `office.install.dir` et `sdk.dir` pointent vers les dossiers d'installation de LibreOffice et de son SDK, respectivement.
- Lancez la création de l'archive avec la commande: `ant`
- Vous trouverez l'archive générée dans le sous-dossier: `dist/`

___

## A été testé avec:

* LibreOffice 24.2.1.2 (x86_64)- Windows 10

* LibreOffice 7.3.7.2 - Lubuntu 22.04

* LibreOffice 24.2.1.2 - Lubuntu 22.04

* LibreOfficeDev 26.2 - Lubuntu 22.04

* LibreOffice 24.8.0.3 (X86_64) - Windows 10(x64) - Python version 3.9.19 (sous Lubuntu 22.04 / VirtualBox 6.1.38)

Je vous encourage en cas de problème :confused:  
de créer un [dysfonctionnement][32]  
J'essaierai de le résoudre :smile:

___

## Historique:

### Introduction:

Ce pilote a été écrit pour contourner certains problèmes inhérents à l'implémentation UNO du pilote JDBC intégré dans LibreOffice / OpenOffice, à savoir:

- L'impossibilité de fournir le chemin de l'archive Java du driver (hsqldb.jar) lors du chargement du pilote JDBC.
- Ne pas pouvoir utiliser les instructions SQL préparées (PreparedStatement) voir [dysfonctionnement #132195][90].

Afin de profiter des dernières fonctionnalités offertes par les bases de données et entre autre HsqlDB, il était nécessaire d'écrire un nouveau pilote.

Jusqu'à la version 0.0.3, ce nouveau pilote n'est qu'une surcouche ou emballage (wrapper) en Python autour des services UNO fournis par le pilote LibreOffice / OpenOffice JDBC défectueux.  
Depuis la version 0.0.4, il a été complètement réécrit en Java sous Eclipse, car qui mieux que Java peut donner accès à JDBC dans l'API UNO?  
Afin de ne pas empêcher le pilote JDBC natif de fonctionner, il se charge lors de l'appel des protocoles suivants:

- `xdbc:*`
- `xdbc:hsqldb:*`
- `xdbc:sqlite:*`
- `xdbc:mariadb:*`
- `xdbc:...`

mais utilise le protocole `jdbc:*` en interne pour se connecter.  
**Depuis la version 1.7.0 le protocole** `xdbc` **à été remplacé par** `juda`.

Il permet également d'offrir des fonctionnalités que le pilote JDBC implémenté dans LibreOffice ne fournit pas, à savoir:

- La gestion des utilisateurs, des roles (groupes) et des privilèges dans Base.
- L'utilisation du type SQL Array dans les requêtes.
- Tout ce que nous sommes prêts à mettre en œuvre.

[Toutes les changements sont consignées dans l'Historique des versions][91]

___

## [![Fluid Attacks Scan][100]][101] Sécurité:

- **Statut de l'analyse statique en direct :** [Alertes de sécurité GitHub][102]
- **Rapports d'audit de la dernière version publiée (CSV) :**
  - [Analyse statique du code SAST (`fluidattacks-sast-results.csv`)][103]
  - [Audit des dépendances SCA (`fluidattacks-sca-results.csv`)][104]

___

## Licence:

**jdbcDriverOOo** est un logiciel libre; vous pouvez le redistribuer et/ou le modifier selon les termes de l'une ou l'autre des licences suivantes (à votre choix):

- La [Mozilla Public License version 2.0][110].
- La [GNU Lesser General Public License][111] telle que publiée par la Free Software Foundation, soit la version 3 de la licence, soit (à votre gré) toute version ultérieure.


[1]: <img/jdbcdriver.svg#collapse>
[2]: <https://prrvchr.github.io/jdbcDriverOOo/fr/>
[3]: <README.md>
[4]: <source/jdbcDriverOOo/registration/TermsOfUse_fr.md>
[5]: <CHANGELOG_fr.md#ce-qui-a-%C3%A9t%C3%A9-fait-pour-la-version-171>
[6]: <CHANGELOG_fr.md#ce-qui-a-%C3%A9t%C3%A9-fait-pour-la-version-170>
[7]: <../../fr/>
[8]: <https://fr.libreoffice.org/download/telecharger-libreoffice/>
[9]: <https://www.openoffice.org/fr/Telecharger/>
[10]: <https://devdocs.io/openjdk~17/java.sql/java/sql/package-summary>
[11]: <https://www.openoffice.org/api/docs/common/ref/com/sun/star/sdbc/module-ix.html>
[12]: <https://www.openoffice.org/api/docs/common/ref/com/sun/star/sdbcx/module-ix.html>
[13]: <https://www.openoffice.org/api/docs/common/ref/com/sun/star/sdb/module-ix.html>
[14]: <http://hsqldb.org/>
[15]: <https://prrvchr.github.io/sqlite-jdbc/README_fr>
[16]: <https://mariadb.com/downloads/connectors/connectors-data-access/java8-connector/>
[17]: <https://jdbc.postgresql.org/>
[18]: <https://www.h2database.com/html/main.html>
[19]: <https://db.apache.org/derby/>
[20]: <https://firebirdsql.org/en/jdbc-driver/>
[21]: <https://prrvchr.github.io/JaybirdEmbedded/README_fr>
[22]: <https://dev.mysql.com/downloads/connector/j/>
[23]: <https://www.oracle.com/fr/database/technologies/appdev/jdbc-downloads.html>
[24]: <https://github.com/prrvchr/mssql-jdbc>
[25]: <https://github.com/spannm/ucanaccess>
[26]: <https://prrvchr.github.io/juda/README_fr>
[27]: <https://github.com/trinodb/trino>
[28]: <https://prrvchr.github.io/jdbcDriverOOo/README_fr#libreoffice-base-avec-trino>
[30]: <https://prrvchr.github.io/jdbcDriverOOo/README_fr#url-de-connexion>
[31]: <https://github.com/prrvchr/jdbcDriverOOo/>
[32]: <https://github.com/prrvchr/jdbcDriverOOo/issues/new>
[33]: <https://github.com/sponsors/prrvchr>
[34]: <https://appdefensealliance.dev/casa>
[35]: <https://wiki.documentfoundation.org/Documentation/HowTo/Install_the_correct_JRE_-_LibreOffice_on_Windows_10/fr>
[36]: <https://adoptium.net/fr/temurin/releases?version=17&os=any&arch=any>
[37]: <https://prrvchr.github.io/jdbcDriverOOo/README_fr#comment-installer-linstrumentation-java>
[38]: <https://fr.libreoffice.org/download/telecharger-libreoffice/>
[39]: <https://bugs.documentfoundation.org/show_bug.cgi?id=139538>
[40]: <https://prrvchr.github.io/HyperSQLOOo/README_fr>
[41]: <https://prrvchr.github.io/jdbcDriverOOo/CHANGELOG_fr#ce-qui-a-%C3%A9t%C3%A9-fait-pour-la-version-110>
[42]: <img/jdbcDriverOOo.svg#middle>
[43]: <https://github.com/prrvchr/jdbcDriverOOo/releases/latest/download/jdbcDriverOOo.oxt>
[44]: <https://img.shields.io/github/downloads/prrvchr/jdbcDriverOOo/latest/total?label=v1.7.0#right>
[45]: <img/jdbcDriverOOo-1_fr.png>
[46]: <img/jdbcDriverOOo-2_fr.png>
[47]: <img/jdbcDriverOOo-3_fr.png>
[48]: <img/jdbcDriverOOo-4_fr.png>
[49]: <img/jdbcDriverOOo-5_fr.png>
[50]: <https://prrvchr.github.io/HyperSQLOOo/README_fr#comment-migrer-une-base-de-donn%C3%A9es-int%C3%A9gr%C3%A9e>
[51]: <img/jdbcDriverOOo-6_fr.png>
[52]: <img/jdbcDriverOOo-7_fr.png>
[53]: <img/jdbcDriverOOo-8_fr.png>
[54]: <img/jdbcDriverOOo-9_fr.png>
[55]: <img/jdbcDriverOOo-10_fr.png>
[56]: <../../juda/fr/>
[57]: <../../judaOOo/fr/>
[58]: <https://github.com/prrvchr/jdbcDriverOOo/issues/8>
[59]: <https://firebirdsql.org/en/firebird-5-0-3>
[60]: <https://github.com/prrvchr/jdbcDriverOOo/releases/latest/download/InstrumentationAgent.jar>
[61]: <https://bugs.documentfoundation.org/show_bug.cgi?id=167071>
[80]: <https://github.com/LibreOffice/loeclipse>
[81]: <https://adoptium.net/temurin/releases/?version=17&package=jdk>
[82]: <https://ant.apache.org/manual/install.html>
[83]: <https://downloadarchive.documentfoundation.org/libreoffice/old/7.6.7.2/>
[84]: <https://github.com/prrvchr/jdbcDriverOOo.git>
[90]: <https://bugs.documentfoundation.org/show_bug.cgi?id=132195>
[91]: <CHANGELOG_fr.md>
[100]: <https://github.com/prrvchr/jdbcDriverOOo/actions/workflows/fluidattacks.yml/badge.svg#right>
[101]: <https://github.com/prrvchr/jdbcDriverOOo/actions/workflows/fluidattacks.yml>
[102]: <https://github.com/prrvchr/jdbcDriverOOo/security/code-scanning>
[103]: <https://github.com/prrvchr/jdbcDriverOOo/releases/latest/download/fluidattacks-sast-results.csv>
[104]: <https://github.com/prrvchr/jdbcDriverOOo/releases/latest/download/fluidattacks-sca-results.csv>
[110]: <https://mozilla.org/MPL/2.0/>
[111]: <https://www.gnu.org/licenses/lgpl-3.0.html>
